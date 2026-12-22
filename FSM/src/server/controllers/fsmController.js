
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

            console.log("CAPI Login Response:", tokenData);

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
