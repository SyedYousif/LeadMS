
const CAPI_BASE_URL =
    process.env.CAPI_BASE_URL || "http://localhost:8089";

async function parseResponse(response) {
    const responseText = await response.text();

    if (!responseText) {
        return {};
    }

    try {
        return JSON.parse(responseText);
    } catch {
        return {};
    }
}

exports.handleFSMEvent = async (req, res) => {
    try {
        const { machine, event, payload = {} } = req.body;

        // ==========================================
        // 1. LOGIN EVENT
        // ==========================================
        if (machine === "authentication" && event === "LOGIN") {

            const { createAuthenticationMachine } =
                await import("../../fsm/machines/authentication.machine.js");

            const authMachine = createAuthenticationMachine({
                onTransition: (transition) => {
                    console.log(
                        "Authentication FSM:",
                        transition.from,
                        "->",
                        transition.to
                    );
                }
            });

            // Select user role.
            const roleEvent =
                payload.role === "branch"
                    ? "SELECT_BRANCH"
                    : payload.role === "helpdesk"
                        ? "SELECT_HELPDESK"
                        : null;

            if (!roleEvent) {
                return res.status(400).json({
                    success: false,
                    message: "Invalid role selection."
                });
            }

            authMachine.send(roleEvent);

            // Validate and submit credentials to FSM.
            const loginTransition = authMachine.send(
                "SUBMIT_LOGIN",
                {
                    userId: payload.userId,
                    password: payload.password,
                    branchCode: payload.branchCode
                }
            );

            if (!loginTransition.accepted) {
                return res.status(400).json({
                    success: false,
                    message: loginTransition.reason
                });
            }

            // Send credentials to CAPI.
            const loginResponse = await fetch(
                `${CAPI_BASE_URL}/core-api/login`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        role: payload.role,
                        branchCode: payload.branchCode || null,
                        userId: payload.userId,
                        password: payload.password
                    })
                }
            );

            console.log("CAPI Login Status:", loginResponse.status);
            console.log(
                "CAPI Login Content-Type:",
                loginResponse.headers.get("content-type")
            );

            const tokenData = await parseResponse(loginResponse);

            if (!loginResponse.ok || !tokenData.access_token) {

                const errorMessage =
                    tokenData.error_description ||
                    tokenData.message ||
                    (loginResponse.status === 401
                        ? "Invalid User ID or Password."
                        : "Authentication failed.");

                authMachine.send("AUTH_FAILURE", {
                    message: errorMessage
                });

                return res.status(
                    loginResponse.status || 401
                ).json({
                    success: false,
                    message: errorMessage
                });
            }

            // Translate selected role into Keycloak role.
            const selectedRole =
                payload.role === "branch"
                    ? "BRANCH_USER"
                    : "HELPDESK_USER";

            console.log("Calling CAPI ValidateLogin...");

            // Validate Keycloak identity and DB2 mapping.
            const validationResponse = await fetch(
                `${CAPI_BASE_URL}/core-api/ValidateLogin`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                        "Authorization": `Bearer ${tokenData.access_token}`
                    },
                    body: JSON.stringify({
                        role: selectedRole,
                        branchCode: payload.branchCode || null
                    })
                }
            );

            console.log(
                "CAPI Validation Status:",
                validationResponse.status
            );

            console.log(
                "CAPI Validation Content-Type:",
                validationResponse.headers.get("content-type")
            );

            const validationRawResponse =
                await validationResponse.text();

            console.log(
                "CAPI Validation Raw Response:",
                validationRawResponse
            );

            let userData = {};

            try {
                userData = validationRawResponse
                    ? JSON.parse(validationRawResponse)
                    : {};
            } catch (error) {
                console.error(
                    "Validation JSON Parsing Error:",
                    error
                );
            }

            if (!validationResponse.ok) {

                const errorMessage =
                    userData.message ||
                    userData.error ||
                    (validationResponse.status === 403
                        ? "You are not authorized to access this branch."
                        : validationResponse.status === 401
                            ? "Authentication failed."
                            : "Branch Code does not match this user.");

                authMachine.send("AUTH_FAILURE", {
                    message: errorMessage
                });

                return res.status(
                    validationResponse.status
                ).json({
                    success: false,
                    message: errorMessage
                });
            }

            // Notify FSM that authentication succeeded.
            const currentUser = {
                role: payload.role,
                userId: payload.userId,
                name: userData.NAME,
                userDbId: userData.USER_ID,
                roleId: userData.ROLE_ID,
                branchId: userData.BRANCH_ID,
                branchCode: userData.BRANCH_CODE || null
            };

            authMachine.send("AUTH_SUCCESS", {
                user: currentUser,
                token: tokenData.access_token
            });

            // Return successful login result to FE.
           return res.json({
    success: true,
    user: currentUser,
    token: tokenData.access_token,
    refreshToken: tokenData.refresh_token || null,
    expiresIn: tokenData.expires_in,
    role: payload.role,
    machineState: authMachine.getSnapshot().state
});
        }


        // ==========================================
        // 2. REFRESH TOKEN EVENT
        // ==========================================
        if (
            machine === "authentication" &&
            event === "REFRESH_TOKEN"
        ) {

            const refreshToken = payload.refreshToken;

            if (!refreshToken) {
                return res.status(400).json({
                    success: false,
                    message: "Refresh token is required."
                });
            }

            try {
                // Forward refresh token request to CAPI.
                const refreshResponse = await fetch(
                    `${CAPI_BASE_URL}/core-api/login/refresh`,
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify({
                            refreshToken: refreshToken
                        })
                    }
                );

                const tokenData =
                    await parseResponse(refreshResponse);

                if (
                    !refreshResponse.ok ||
                    !tokenData.access_token
                ) {
                    return res.status(
                        refreshResponse.status || 401
                    ).json({
                        success: false,
                        message:
                            tokenData.error_description ||
                            tokenData.message ||
                            "Session expired. Please log in again."
                    });
                }

                // Return the new tokens to FE.
                return res.json({
                    success: true,
                    token: tokenData.access_token,
                    refreshToken:
                        tokenData.refresh_token || refreshToken,
                    expiresIn: tokenData.expires_in
                });

            } catch (error) {
                console.error(
                    "FSM Token Refresh Error:",
                    error
                );

                return res.status(500).json({
                    success: false,
                    message:
                        "Unable to refresh authentication session."
                });
            }
        }


        // ==========================================
        // 3. BRANCH DASHBOARD EVENT
        // ==========================================
        if (
            machine === "dashboard" &&
            (
                event === "LOAD_DASHBOARD" ||
                event === "SEARCH_ACTIVITIES"
            )
        ) {

            const accessToken = payload.accessToken;

            if (!accessToken) {
                return res.status(401).json({
                    success: false,
                    message: "Access token is required."
                });
            }

            if (!payload.branchCode) {
                return res.status(400).json({
                    success: false,
                    message: "Branch code is required."
                });
            }

            try {
                const dashboardResponse = await fetch(
                    `${CAPI_BASE_URL}/core-api/BranchUserDashboardDetails`,
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json",
                            "Authorization": `Bearer ${accessToken}`
                        },
                        body: JSON.stringify({
                            BRANCH_CODE: payload.branchCode,
                            ACTIVITY_DATETIME: payload.activityDate || null
                        })
                    }
                );

                const dashboardData =
                    await parseResponse(dashboardResponse);

                if (!dashboardResponse.ok) {
                    return res.status(dashboardResponse.status).json({
                        success: false,
                        message:
                            dashboardData.message ||
                            dashboardData.error ||
                            "Unable to fetch branch dashboard."
                    });
                }

                return res.json({
                    success: true,
                    dashboard: dashboardData
                });

            } catch (error) {
                console.error("Branch Dashboard Error:", error);

                return res.status(500).json({
                    success: false,
                    message: "Unable to fetch branch dashboard."
                });
            }
        }



        // ==========================================
        // HELPDESK DASHBOARD EVENT
        // ==========================================
        if (
            machine === "dashboard" &&
            event === "LOAD_HELPDESK_DASHBOARD"
        ) {

            const accessToken = payload.accessToken;

            if (!accessToken) {
                return res.status(401).json({
                    success: false,
                    message: "Access token is required."
                });
            }

            try {
                const dashboardResponse = await fetch(
                    `${CAPI_BASE_URL}/core-api/HelpDeskDashboardDetails`,
                    {
                        method: "GET",
                        headers: {
                            "Authorization": `Bearer ${accessToken}`
                        }
                    }
                );

                const dashboardData =
                    await parseResponse(dashboardResponse);

                if (!dashboardResponse.ok) {
                    return res.status(dashboardResponse.status).json({
                        success: false,
                        message:
                            dashboardData.message ||
                            dashboardData.error ||
                            "Unable to fetch helpdesk dashboard."
                    });
                }

                return res.json({
                    success: true,
                    dashboard: dashboardData
                });

            } catch (error) {
                console.error("Helpdesk Dashboard Error:", error);

                return res.status(500).json({
                    success: false,
                    message: "Unable to fetch helpdesk dashboard."
                });
            }
        }


// ==========================================
// CUSTOMER INFORMATION - SEARCH
// ==========================================
if (
    machine === "customerInformation" &&
    event === "SEARCH_CUSTOMERS"
) {
    const accessToken = payload.accessToken;
    const criteria = payload.criteria || {};

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    // Convert frontend search criteria into the CAPI DTO format.
    const searchRequest = {
        CUSTOMER_NAME: criteria.customerName || null,
        LEAD_ID: criteria.leadId
            ? Number(criteria.leadId)
            : null,
        CNIC: criteria.cnic || null,
        CONTACT_NO: criteria.contactNumber || null,
        STATUS_ID: criteria.statusId
            ? Number(criteria.statusId)
            : null
    };

    // At least one search filter must be provided.
    const hasFilter = Object.values(searchRequest).some(
        value => value !== null && value !== ""
    );

    if (!hasFilter) {
        return res.status(400).json({
            success: false,
            message: "Please provide at least one search filter."
        });
    }

    try {
        const searchResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/CustomerInformation?action=search`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${accessToken}`
                },
                body: JSON.stringify(searchRequest)
            }
        );

        const searchData = await parseResponse(searchResponse);

        if (!searchResponse.ok) {
            return res.status(searchResponse.status).json({
                success: false,
                message:
                    searchData.message ||
                    searchData.error ||
                    "Unable to search customer records."
            });
        }

        return res.json({
            success: true,
            results: Array.isArray(searchData) ? searchData : []
        });

    } catch (error) {
        console.error("Customer Information Search Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to search customer records."
        });
    }
}



// ==========================================
// CUSTOMER INFORMATION - SAVE / SUBMIT
// ==========================================
if (
    machine === "customerInformation" &&
    (event === "SAVE_DRAFT" || event === "SUBMIT_LEAD")
) {
    const accessToken = payload.accessToken;
    const record = payload.record;

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    if (!record || typeof record !== "object" || Array.isArray(record)) {
        return res.status(400).json({
            success: false,
            message: "Customer information record is required."
        });
    }

    // ==========================================
// CUSTOMER INFORMATION VALIDATIONS
// ==========================================

// 1. Customer Name - Alphabets and spaces only
if (
    record.CUSTOMER_NAME &&
    !/^[\p{L} ]+$/u.test(record.CUSTOMER_NAME.trim())
) {
    return res.status(400).json({
        success: false,
        message: "Customer name must contain alphabets only."
    });
}

if (
    record.CONTACT_NO &&
    !/^\d{11}$/.test(String(record.CONTACT_NO))
)
 {
    return res.status(400).json({
        success: false,
        message: "Enter a vaild Contact number."
    });
}

if (
    record.CNIC &&
    !/^\d{13}$/.test(String(record.CNIC))
) {
    return res.status(400).json({
        success: false,
        message: "Enter a vaild CNIC Number."
    });
}

if (
    record.EMAIL &&
    !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(record.EMAIL.trim())
) {
    return res.status(400).json({
        success: false,
        message: "Please enter a valid email address."
    });
}

if (
    record.REFERRAL_NAME &&
    !/^[\p{L} ]+$/u.test(record.REFERRAL_NAME.trim())
) {
    return res.status(400).json({
        success: false,
        message: "Referral name must contain alphabets only."
    });
}
if (
    record.REFERRAL_NUMBER &&
    !/^\d{11}$/.test(String(record.REFERRAL_NUMBER))
)
 {
    return res.status(400).json({
        success: false,
        message: "Enter a vaild Referral number."
    });
}

    // Determine whether this is a draft or submitted lead.
    const isSubmitted = event === "SUBMIT_LEAD" ? 1 : 0;

    try {
        const customerResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/CustomerInformation?action=create`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${accessToken}`
                },
                body: JSON.stringify({
                    ...record,
                    IS_SUBMITTED: isSubmitted
                })
            }
        );

        const customerData = await parseResponse(customerResponse);

        if (!customerResponse.leadId) {
            return res.status(customerResponse.status).json({
                success: false,
                message:
                    customerData.message ||
                    customerData.error ||
                    "Unable to save customer information."
            });
        }

        return res.json({
            success: true,
            message: isSubmitted === 1
                ? "Lead submitted successfully."
                : "Lead saved successfully.",
            isSubmitted,
            record: customerData
        });

    } catch (error) {
        console.error("Customer Information Save Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to process customer information."
        });
    }
}

if (
    machine === "reports" &&
    event === "LOAD_BRANCHES"
) {
    const accessToken = payload.accessToken;

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    try {
        const response = await fetch(
            `${CAPI_BASE_URL}/core-api/Branches`,
            {
                method: "GET",
                headers: {
                    "Authorization": `Bearer ${accessToken}`
                }
            }
        );

        const data = await parseResponse(response);

        if (!response.ok) {
            return res.status(response.status).json({
                success: false,
                message: data.message || "Unable to load branches."
            });
        }

        return res.json({
            success: true,
            branches: Array.isArray(data) ? data : []
        });

    } catch (error) {
        console.error("Load Branches Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to load branches."
        });
    }
}


// ==========================================
// VIEW REPORT - BRANCH USER & HELPDESK
// ==========================================
if (
    machine === "reports" &&
    event === "LOAD_REPORT"
) {
    const accessToken = payload.accessToken;
    const role = payload.role;
    
    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    if (role !== "branch" && role !== "helpdesk") {
        return res.status(400).json({
            success: false,
            message: "Invalid View Report role."
        });
    }

    const filters = payload;

    // Convert frontend lead type into DB2 LOV IDs.
    const leadAvenueMap = {
        self: 1,
        existing: 3
    };

    // Convert frontend status labels into DB2 status IDs.
    const statusMap = {
    "closed": 1,
    "convert to client": 2,
    "under follow up": 3
};

    const leadAvenueId = filters.leadType
        ? leadAvenueMap[String(filters.leadType).trim().toLowerCase()] ?? null
        : null;

    const statusId = filters.status
        ? statusMap[String(filters.status).trim().toLowerCase()] ?? null
        : null;

    if (filters.leadType && leadAvenueId === null) {
        return res.status(400).json({
            success: false,
            message: "Invalid lead type."
        });
    }

    if (filters.status && statusId === null) {
        return res.status(400).json({
            success: false,
            message: "Invalid lead status."
        });
    }

    // Construct the request expected by CAPI.
    const reportRequest = {
        LEAD_AVENUE_ID: leadAvenueId,
        STATUS_ID: statusId,
        LEAD_ID: filters.leadId
            ? Number(filters.leadId)
            : null,
        CUSTOMER_NAME: filters.customer || null,
        CONTACT_NO: filters.contactNumber || null,
        CNIC: filters.cnic || null,
        BRANCH_CODE: role === "branch"
    ? (payload.branchCode || filters.branchCode || null)
    : (filters.branchCode || null),
        DateFrom: filters.dateFrom || null,
        DateTo: filters.dateTo || null,

        // Helpdesk: submitted records only.
        // Branch: drafts and submitted records.
        IS_SUBMITTED: role === "helpdesk" ? 1 : null
    };

    // Ensure at least one search filter is provided.
    const hasFilter = Object.entries(reportRequest).some(
        ([key, value]) =>
            value !== null &&
            value !== ""
    );

    if (!hasFilter) {
        return res.status(400).json({
            success: false,
            message: "Please provide at least one search filter."
        });
    }

    try {
        const reportResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/ViewReport`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${accessToken}`
                },
                body: JSON.stringify(reportRequest)
            }
        );

        const reportData = await parseResponse(reportResponse);

        if (!reportResponse.ok) {
            return res.status(reportResponse.status).json({
                success: false,
                message:
                    reportData.message ||
                    reportData.error ||
                    "Unable to fetch View Report records."
            });
        }

        return res.json({
            success: true,
            records: Array.isArray(reportData)
                ? reportData
                : []
        });

    } catch (error) {
        console.error("View Report FSM Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to fetch View Report records."
        });
    }
}

// ==========================================
// ACCOUNT LOOKUP EVENT
// ==========================================
if (
    machine === "customerInformation" &&
    event === "LOOKUP_ACCOUNT"
) {
    const accessToken = payload.accessToken;
    const accountNumber = payload.accountNumber;

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    if (!accountNumber || !accountNumber.trim()) {
        return res.status(400).json({
            success: false,
            message: "Account number is required."
        });
    }

    try {
        const accountResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/Account/${encodeURIComponent(accountNumber.trim())}`,
            {
                method: "GET",
                headers: {
                    "Authorization": `Bearer ${accessToken}`
                }
            }
        );

        const accountData = await parseResponse(accountResponse);

        if (!accountResponse.ok) {
            return res.status(accountResponse.status).json({
                success: false,
                message:
                    accountData.message ||
                    accountData.error ||
                    "Unable to find account."
            });
        }

        return res.json({
            success: true,
            account: accountData
        });

    } catch (error) {
        console.error("Account Lookup Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to retrieve account details."
        });
    }
}

// ==========================================
// CREATE ACTIVITY - SEARCH LEADS
// ==========================================
if (
    machine === "createActivity" &&
    event === "SEARCH_LEADS"
) {
    const accessToken = payload.accessToken;
    const filters = payload.filters || {};

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    // Convert frontend lead type into DB2 avenue IDs.
    const leadAvenueMap = {
        "self generated": 1,
        "existing customer": 3
    };

    // Convert frontend assignment status into DB2 LOV IDs.
    const assignmentStatusMap = {
        "assign": 70,
        "unassign": 71
    };

    const leadAvenueId = filters.leadSource
        ? leadAvenueMap[
            String(filters.leadSource).trim().toLowerCase()
        ] ?? null
        : null;

    const assignStatusId = filters.status
        ? assignmentStatusMap[
            String(filters.status).trim().toLowerCase()
        ] ?? null
        : null;

    if (filters.leadSource && leadAvenueId === null) {
        return res.status(400).json({
            success: false,
            message: "Invalid lead type selected."
        });
    }

    if (filters.status && assignStatusId === null) {
        return res.status(400).json({
            success: false,
            message: "Invalid assignment status selected."
        });
    }

    const searchRequest = {
        LEAD_AVENUE_ID: leadAvenueId,
        ASSIGN_STATUS_ID: assignStatusId,
        CUSTOMER_NAME: filters.customerName?.trim() || null
    };

    try {
        const searchResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/LeadActivity?action=search`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${accessToken}`
                },
                body: JSON.stringify(searchRequest)
            }
        );

        const searchData = await parseResponse(searchResponse);

        if (!searchResponse.ok) {
            return res.status(searchResponse.status).json({
                success: false,
                message:
                    searchData.message ||
                    searchData.error ||
                    "Unable to search leads."
            });
        }

        return res.json({
            success: true,
            leads: Array.isArray(searchData) ? searchData : []
        });

    } catch (error) {
        console.error("Create Activity Lead Search Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to search leads."
        });
    }
}

// ==========================================
// CREATE ACTIVITY - SAVE TO DB2
// ==========================================
if (
    machine === "createActivity" &&
    event === "CREATE_ACTIVITY"
) {
    const accessToken = payload.accessToken;
    const activity = payload.activity;

    if (!accessToken) {
        return res.status(401).json({
            success: false,
            message: "Access token is required."
        });
    }

    if (!activity || typeof activity !== "object") {
        return res.status(400).json({
            success: false,
            message: "Activity details are required."
        });
    }

    if (!activity.LEAD_ID) {
        return res.status(400).json({
            success: false,
            message: "Lead ID is required."
        });
    }

    try {
        const activityResponse = await fetch(
            `${CAPI_BASE_URL}/core-api/LeadActivity?action=create`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${accessToken}`
                },
                body: JSON.stringify(activity)
            }
        );

        const activityData = await parseResponse(activityResponse);

        if (!activityResponse.ok) {
            return res.status(activityResponse.status).json({
                success: false,
                message:
                    activityData.message ||
                    activityData.error ||
                    "Unable to save lead activity."
            });
        }

        return res.json({
            success: true,
            message: "Activity saved successfully.",
            activity: activityData
        });

    } catch (error) {
        console.error("Create Activity Error:", error);

        return res.status(500).json({
            success: false,
            message: "Unable to save lead activity."
        });
    }
}




        // ==========================================
        // 3. FALLBACK FOR OTHER FSM EVENTS
        // ==========================================
        return res.json({
            success: true,
            machine,
            event,
            message: "FSM event received"
        });

    } catch (error) {
        console.error("FSM Controller Error:", error);
        console.error("Error Stack:", error.stack);

        return res.status(500).json({
            success: false,
            message:
                error.message ||
                "Authentication service is currently unavailable."
        });
    }
};
