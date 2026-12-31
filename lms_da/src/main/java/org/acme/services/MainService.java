package org.acme.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.acme.database.accountQueries.accountQuery;
import org.acme.database.activityQueries.activityInsertQuery;
import org.acme.database.activityQueries.activitySearchQuery;
import org.acme.dtos.searchActivityRequestDTO;
import org.acme.dtos.searchActivityResponseDTO;
import org.acme.dtos.viewReportRequestDTO;
import org.acme.dtos.viewReportResponseDTO;
import org.acme.connection.Datasources;
import org.acme.database.dashboardQueries.branchUserDashboardQuery;
import org.acme.database.dashboardQueries.helpDeskDashboardQuery;
import org.acme.database.viewReportQueries.viewReportQuery;
import org.acme.dtos.AuthenticatedUserDTO;
import org.acme.dtos.branchDTO;
import org.acme.dtos.branchUserDashboardRequestDTO;
import org.acme.dtos.branchUserDashboardResponseDTO;
import org.acme.dtos.custInfoSearchRequestDTO;
import org.acme.dtos.custInfoSearchResponseDTO;
import org.acme.dtos.helpDeskDashboardResponseDTO;
import org.acme.dtos.insertActivityRequestDTO;
import org.acme.dtos.insertActivityResponseDTO;
import org.acme.dtos.leadActivityDTO;
import org.acme.database.customerInfoQueries.custInfoSearchQuery;
import org.acme.database.customerInfoQueries.customerInfoQuery;
import org.acme.dtos.customerInfoRequestDTO;
import org.acme.dtos.customerInfoResponseDTO;
import org.jboss.logging.Logger;

import org.acme.util.Utility;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class MainService {
    @Inject
    Datasources datasources;

    @Inject
    Utility utilityObj;

    private static final Logger logger = Logger.getLogger(MainService.class);

    public branchUserDashboardResponseDTO getBranchUserDashboard(
        branchUserDashboardRequestDTO request) throws Exception {

    logger.info("Starting Branch User Dashboard database operations");

    String branchCode = request.getBRANCH_CODE();

    LocalDate activityDate = request.getACTIVITY_DATETIME();

    branchUserDashboardResponseDTO response =
        new branchUserDashboardResponseDTO();

    // 1. Total Generated Leads
    response.setTotalGeneratedLeads(
        executeCountQuery(
            branchUserDashboardQuery.getTotalGeneratedLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 2. Total Assigned Leads
    response.setTotalAssignedLeads(
        executeCountQuery(
            branchUserDashboardQuery
                .getTotalAssignedLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 3. Closed Leads
    response.setClosedLeads(
        executeCountQuery(
            branchUserDashboardQuery
                .getClosedLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 4. Converted Leads
    response.setConvertedLeads(
        executeCountQuery(
            branchUserDashboardQuery
                .getConvertToClientLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 5. Leads Under Follow Up
    response.setLeadsUnderFollowUp(
        executeCountQuery(
            branchUserDashboardQuery
                .getUnderFollowUpLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 6. New Leads
    response.setNewLeads(
        executeCountQuery(
            branchUserDashboardQuery
                .getNewLeadsQry(request)
                .get("queryString"),
            branchCode
        )
    );

    // 7. NTB Leads (Graph)
    response.setTotalNTBLeads(
        getGraphNTBCount(request)
    );

// 8. ETB Leads (Graph)
    response.setTotalETBLeads(
        getGraphETBCount(request)
    );

    response.setTotalEmployees(
        getGraphEmployeeCount(request)
    );

    response.setTotalVendorDistributorLeads(
        getGraphVendorCount(request)
    );

  // 9, 10 and 11. Activity Lists
if (activityDate != null) {

    response.setCallActivities(
        executeActivityQuery(
            branchUserDashboardQuery.getCallLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

    response.setEmailActivities(
        executeActivityQuery(
            branchUserDashboardQuery.getEmailLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

    response.setVisitActivities(
        executeActivityQuery(
            branchUserDashboardQuery.getVisitLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

} else {
    response.setCallActivities(new ArrayList<>());
    response.setEmailActivities(new ArrayList<>());
    response.setVisitActivities(new ArrayList<>());
}

    logger.info("Branch User Dashboard database operations completed successfully");

    return response;
}

    // 12. NTB Leads Count
public Long getGraphNTBCount(
        branchUserDashboardRequestDTO request) throws Exception {

    String query = branchUserDashboardQuery
            .getGraphNTBQry(request)
            .get("queryString");

    return executeCountQuery(query, request.getBRANCH_CODE());
}


// 13. ETB Leads Count
public Long getGraphETBCount(
        branchUserDashboardRequestDTO request) throws Exception {

    String query = branchUserDashboardQuery
            .getGraphETBQry(request)
            .get("queryString");

    return executeCountQuery(query, request.getBRANCH_CODE());
}

public Long getGraphEmployeeCount(
        branchUserDashboardRequestDTO request) throws Exception {

    String query = branchUserDashboardQuery
            .getGraphEmployeeQry(request)
            .get("queryString");

    return executeCountQuery(query, request.getBRANCH_CODE());
}

public Long getGraphVendorCount(
        branchUserDashboardRequestDTO request) throws Exception {

    String query = branchUserDashboardQuery
            .getGraphVendorQry(request)
            .get("queryString");

    return executeCountQuery(query, request.getBRANCH_CODE());
}



public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {

    logger.info("Starting Helpdesk Dashboard database operations");

    helpDeskDashboardResponseDTO response =
            new helpDeskDashboardResponseDTO();

    // 1. Total Generated Leads
    response.setTotalGeneratedLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getTotalGeneratedLeadsQry()
                            .get("queryString")
            )
    );

    // 2. Total Assigned Leads
    response.setTotalAssignedLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getTotalAssignedLeadsQry()
                            .get("queryString")
            )
    );

    // 3. Closed Leads
    response.setClosedLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getClosedLeadsQry()
                            .get("queryString")
            )
    );

    // 4. Converted Leads
    response.setConvertedLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getConvertToClientLeadsQry()
                            .get("queryString")
            )
    );

    // 5. Leads Under Follow Up
    response.setLeadsUnderFollowUp(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getUnderFollowUpLeadsQry()
                            .get("queryString")
            )
    );

    // 6. New Leads
    response.setNewLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getNewLeadsQry()
                            .get("queryString")
            )
    );

    // 7. NTB Leads
    response.setTotalNTBLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getGraphNTBQry()
                            .get("queryString")
            )
    );

    // 8. ETB Leads
    response.setTotalETBLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getGraphETBQry()
                            .get("queryString")
            )
    );

    // 9. Employee-Avenue Leads
    response.setTotalEmployees(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getGraphEmployeeQry()
                            .get("queryString")
            )
    );

    // 10. Vendor/Distributor-Avenue Leads
    response.setTotalVendorDistributorLeads(
            executeGlobalCountQuery(
                    helpDeskDashboardQuery
                            .getGraphVendorQry()
                            .get("queryString")
            )
    );

    logger.info("Helpdesk Dashboard database operations completed successfully");

    return response;
}


public Long executeGlobalCountQuery(String query) throws Exception {

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        try (ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }

            return 0L;
        }

    } catch (Exception e) {
        logger.errorf(
                "Global database count query failed. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

    public Long executeCountQuery(String query, String branchCode) throws Exception {

    try {
        try (Connection connection = datasources.getTieUpConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, branchCode);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }

                return 0L;
            }
        }

    } catch (Exception e) {
        logger.errorf(
                "Database count query failed. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}


    public List<leadActivityDTO> executeActivityQuery(
        String query,
        String branchCode,
        LocalDate activityDate) throws Exception {

    List<leadActivityDTO> result = new ArrayList<>();

    try (Connection connection =
             datasources.getTieUpConnection();

         PreparedStatement statement =
             connection.prepareStatement(query)) {

        statement.setString(1, branchCode);

statement.setTimestamp(
    2,
    Timestamp.valueOf(activityDate.atStartOfDay())
);

statement.setTimestamp(
    3,
    Timestamp.valueOf(activityDate.plusDays(1).atStartOfDay())
);

        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                leadActivityDTO dto =
                    new leadActivityDTO();

                dto.setCUSTOMER_NAME(rs.getString("CUSTOMER_NAME"));

Timestamp timestamp = rs.getTimestamp("ACTIVITY_DATETIME");

if (timestamp != null) {
    dto.setACTIVITY_DATETIME(timestamp.toLocalDateTime());
}

                result.add(dto);
            }
        }
    }catch (Exception e) {
    logger.errorf(
            "Activity database query failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}

    return result;
    }

    // =========================================
// FIND ACCOUNT BY ACCOUNT NUMBER
// =========================================

public Map<String, Object> getAccountByNumber(
        String accountNumber, Long leadId) throws Exception {

    if (accountNumber == null || accountNumber.isBlank()) {
        throw new IllegalArgumentException(
                "Account number is required");
    }

    String normalizedAccountNumber = accountNumber.trim();

    String query = accountQuery.getAccountByNumberQry()
            .get("queryString");

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement ps = connection.prepareStatement(query)) {

        ps.setString(1, normalizedAccountNumber);

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                return null;
            }

            Long accountId = rs.getLong("ID");

            Map<String, Object> account = new java.util.HashMap<>();

            account.put("ID", accountId);
            account.put("ACCOUNT_NUMBER",
                    rs.getString("ACCOUNT_NUMBER"));
            account.put("ACCOUNT_TITLE",
                    rs.getString("ACCOUNT_TITLE"));

            if (rs.next()) {
                throw new SQLException(
                        "Multiple accounts found for the same account number");
            }

            // Check whether this account is already linked to another lead.
            String duplicateQuery;

            if (leadId == null) {
                // New lead: check all existing leads.
                duplicateQuery =
                        "SELECT LEAD_ID " +
                        "FROM LMS.LEADS " +
                        "WHERE ACCOUNT_ID = ? " +
                        "FETCH FIRST 1 ROW ONLY";
            } else {
                // Existing lead: exclude the current lead.
                duplicateQuery =
                        "SELECT LEAD_ID " +
                        "FROM LMS.LEADS " +
                        "WHERE ACCOUNT_ID = ? " +
                        "AND LEAD_ID <> ? " +
                        "FETCH FIRST 1 ROW ONLY";
            }

            try (PreparedStatement duplicatePs =
                         connection.prepareStatement(duplicateQuery)) {

                duplicatePs.setLong(1, accountId);

                if (leadId != null) {
                    duplicatePs.setLong(2, leadId);
                }

                try (ResultSet duplicateRs =
                             duplicatePs.executeQuery()) {

                    if (duplicateRs.next()) {
                        throw new IllegalArgumentException(
                                "Account already has a lead assigned.");
                    }
                }
            }

            return account;
        }

    } catch (Exception e) {

        logger.error("Account lookup failed", e);
        throw e;
    }
}

// =========================================
// REGISTER NEW ACCOUNT
// =========================================

public Long insertAccount(
        String accountNumber,
        String accountTitle) throws Exception {

    if (accountNumber == null || accountNumber.isBlank()) {
        throw new IllegalArgumentException(
                "Account number is required");
    }

    if (accountTitle == null || accountTitle.isBlank()) {
        throw new IllegalArgumentException(
                "Account title is required");
    }

    String normalizedAccountNumber = accountNumber.trim();
    String normalizedAccountTitle = accountTitle.trim();

    String query = accountQuery.insertAccountQry()
            .get("queryString");

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement ps = connection.prepareStatement(
                 query,
                 new String[]{"ID"})) {

        ps.setString(1, normalizedAccountNumber);
        ps.setString(2, normalizedAccountTitle);

        int rows = ps.executeUpdate();

        if (rows != 1) {
            throw new SQLException(
                    "Account registration failed");
        }

        try (ResultSet keys = ps.getGeneratedKeys()) {

            if (!keys.next()) {
                throw new SQLException(
                        "Unable to retrieve generated ACCOUNT ID");
            }

            return keys.getLong(1);
        }

    } catch (Exception e) {

        logger.error("Account registration failed", e);
        throw e;
    }
}


    

public customerInfoResponseDTO insertCustomerInformation(
        customerInfoRequestDTO request) throws Exception {

    logger.info("Starting Customer Information database operation");

    if (request == null) {
        throw new IllegalArgumentException("Customer information request cannot be empty");
    }

    Connection connection = null;

    try {
        connection = datasources.getTieUpConnection();
        connection.setAutoCommit(false);

        // =========================================
        // STEP 1: RESOLVE BRANCH_ID
        // =========================================

        if (request.getBRANCH_CODE() == null ||
                request.getBRANCH_CODE().isBlank()) {
            throw new IllegalArgumentException("Branch code is required");
        }

        String branchQuery =
                customerInfoQuery.getBranchIdByCodeQry(request)
                        .get("queryString");

        long branchId;

        try (PreparedStatement ps =
                     connection.prepareStatement(branchQuery)) {

            ps.setString(1, request.getBRANCH_CODE());

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException("Invalid branch code");
                }

                branchId = rs.getLong("BRANCH_ID");

                if (rs.next()) {
                    throw new SQLException("Multiple branches found for branch code");
                }
            }
        }

        // =========================================
        // STEP 2: VALIDATE REQUEST VALUES
        // =========================================

        Long leadId = request.getLEAD_ID();
        Long existingLeadAvenueId = null;
Long existingLeadAccountId = null;

// For existing leads, retrieve authoritative database values.
if (leadId != null) {

    String existingLeadSql =
            "SELECT LEAD_AVENUE_ID, ACCOUNT_ID " +
            "FROM LMS.LEADS " +
            "WHERE LEAD_ID = ? AND BRANCH_ID = ?";

    try (PreparedStatement ps =
                 connection.prepareStatement(existingLeadSql)) {

        ps.setLong(1, leadId);

        // branchId is resolved in STEP 1.
        ps.setLong(2, branchId);

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new jakarta.ws.rs.ForbiddenException(
                        "Lead not found or you are not authorized to update it");
            }

            existingLeadAvenueId =
                    rs.getLong("LEAD_AVENUE_ID");

            long existingAccountValue =
                    rs.getLong("ACCOUNT_ID");

            existingLeadAccountId =
                    rs.wasNull() ? null : existingAccountValue;
        }
    }
}

        int isSubmitted = request.getIS_SUBMITTED() == null
                ? 0
                : request.getIS_SUBMITTED();

        if (isSubmitted != 0 && isSubmitted != 1) {
            throw new IllegalArgumentException(
                    "IS_SUBMITTED must be either 0 or 1");
        }


        long generatedLeadId;
        Long generatedReportId = null;

        // =========================================
// STEP 2A: RESOLVE ACCOUNT_ID
// =========================================

// Keep a single accountId variable for both the account lookup
// and the subsequent LEADS insert/update.
Long accountId = null;
Long leadAvenueId;

if (leadId != null) {

    // Existing lead: database is authoritative.
    leadAvenueId = existingLeadAvenueId;

    if (!java.util.Objects.equals(leadAvenueId, request.getLEAD_AVENUE_ID())) {
        throw new IllegalArgumentException(
                "Lead avenue cannot be changed through Customer Information. " +
                "Use the Convert to Client activity to convert an NTB lead.");
    }

} else {

    // New lead: use the requested avenue.
    leadAvenueId = request.getLEAD_AVENUE_ID();
}

if (leadAvenueId == null ||
        (!Long.valueOf(1L).equals(leadAvenueId) &&
         !Long.valueOf(3L).equals(leadAvenueId))) {
    throw new IllegalArgumentException(
            "Invalid lead avenue. Only NTB (1) and ETB (3) are allowed");
}

// ETB: Account number is mandatory and must exist.
// For an existing ETB lead, this lookup intentionally allows the user
// to select a different existing LMS.ACCOUNTS record. The lead is relinked
// by updating LEADS.ACCOUNT_ID; the LMS.ACCOUNTS row is never modified.
if (Long.valueOf(3L).equals(leadAvenueId)) {

    String accountNumber = request.getACCOUNT_NUMBER();

    if (accountNumber == null || accountNumber.isBlank()) {
        throw new IllegalArgumentException(
                "Account number is required for ETB leads");
    }

    String accountSql =
            "SELECT ID FROM LMS.ACCOUNTS WHERE ACCOUNT_NUMBER = ?";

    try (PreparedStatement ps =
                 connection.prepareStatement(accountSql)) {

        ps.setString(1, accountNumber.trim());

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new IllegalArgumentException(
                        "Account number does not exist in LMS.ACCOUNTS");
            }

            accountId = rs.getLong("ID");

            if (rs.next()) {
                throw new SQLException(
                        "Multiple accounts found for the same account number");
            }
        }
        // Check whether this account is already assigned to another lead.
String duplicateAccountSql;

if (leadId == null) {
    // New lead: check all existing leads.
    duplicateAccountSql =
            "SELECT LEAD_ID " +
            "FROM LMS.LEADS " +
            "WHERE ACCOUNT_ID = ? " +
            "FETCH FIRST 1 ROW ONLY";
} else {
    // Existing lead: exclude the current lead being edited.
    duplicateAccountSql =
            "SELECT LEAD_ID " +
            "FROM LMS.LEADS " +
            "WHERE ACCOUNT_ID = ? " +
            "AND LEAD_ID <> ? " +
            "FETCH FIRST 1 ROW ONLY";
}

try (PreparedStatement duplicatePs =
             connection.prepareStatement(duplicateAccountSql)) {

    duplicatePs.setLong(1, accountId);

    if (leadId != null) {
        duplicatePs.setLong(2, leadId);
    }

    try (ResultSet duplicateRs = duplicatePs.executeQuery()) {

        if (duplicateRs.next()) {
            throw new IllegalArgumentException(
                    "Account already has a lead assigned."
            );
        }
    }
}
    }

} else if (Long.valueOf(1L).equals(leadAvenueId)) {

    // NTB: Do not resolve or create accounts.
    accountId = existingLeadAccountId;

    if (accountId != null) {
        throw new SQLException(
                "An unconverted NTB lead must not have an ACCOUNT_ID");
    }
}
// NTB: ACCOUNT_ID must remain NULL.
// Do not look up or create an account here.

        // =========================================
        // STEP 3: UPDATE EXISTING RECORD
        // =========================================

        if (leadId != null) {

            logger.infof("Updating existing lead: %d", leadId);

            // Update LEADS
            String updateLeadSql =
                    customerInfoQuery.updateLeadData(request)
                            .get("queryString");

            try (PreparedStatement ps =
                         connection.prepareStatement(updateLeadSql)) {

                ps.setLong(1, request.getLEAD_AVENUE_ID());
                ps.setString(2, request.getCUSTOMER_NAME());
                ps.setString(3, request.getCONTACT_NO());
                ps.setString(4, request.getEMAIL());
                ps.setString(5, request.getCURRENT_ADDRESS());
                ps.setString(6, request.getCURRENT_CITY());
                ps.setString(7, request.getCNIC());

if (accountId != null) {
    ps.setLong(8, accountId);
} else {
    ps.setNull(8, Types.BIGINT);
}
                ps.setInt(9, isSubmitted);
                ps.setString(10, request.getREMARKS());
                ps.setLong(11, leadId);
                ps.setLong(12, branchId);

                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new jakarta.ws.rs.ForbiddenException(
                            "Lead not found or you are not authorized to update it");
                }
            }

            // Update CUSTOMER_VISIT_REPORTS
            String updateReportSql =
                    customerInfoQuery.updateCustomerData(request)
                            .get("queryString");

            try (PreparedStatement ps =
                         connection.prepareStatement(updateReportSql)) {


               ps.setObject(1, request.getCUSTOMER_TYPE_ID());
ps.setObject(2, request.getBUSINESS_TYPE_ID());
ps.setObject(3, request.getCUSTOMER_CATEGORY_ID());
ps.setObject(4, request.getVISIT_PURPOSE_ID());
ps.setObject(5, request.getPERSONS_VISITING_ID());
ps.setObject(6, request.getCLASSIFICATION_ID());

ps.setString(7, request.getINDUSTRY_SECTOR());
ps.setString(8, request.getKEY_PERSONS_MET());
ps.setString(9, request.getBANKING_WITH());
ps.setString(10, request.getOTHER_BANKS_FACILITIES());
ps.setString(11, request.getPREMISES_ADDRESS());
ps.setString(12, request.getNEXT_VISIT_DEPT());
ps.setString(13, request.getNEXT_VISIT_OFFICIALS());
ps.setString(14, request.getKEY_SUPPLIER());
ps.setString(15, request.getKEY_BUYER());
ps.setString(16, request.getVISIT_SUMMARY());
ps.setString(17, request.getREFERRAL_NAME());
ps.setString(18, request.getREFERRAL_NUMBER());

ps.setLong(19, leadId);
                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new SQLException(
                            "Customer visit report not found for this lead");
                }
            }

            // Retrieve the existing REPORT_ID
            String reportIdQuery =
                    "SELECT REPORT_ID " +
                    "FROM LMS.CUSTOMER_VISIT_REPORTS " +
                    "WHERE LEAD_ID = ?";

            try (PreparedStatement ps =
                         connection.prepareStatement(reportIdQuery)) {

                ps.setLong(1, leadId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Unable to retrieve existing REPORT_ID");
                    }

                    generatedReportId = rs.getLong("REPORT_ID");

                    if (rs.next()) {
                        throw new SQLException(
                                "Multiple visit reports found for this lead");
                    }
                }
            }

            generatedLeadId = leadId;

        } else {

            // =========================================
            // STEP 4: INSERT NEW LEAD
            // =========================================

            logger.info("Creating a new lead");

            String leadQuery =
                    customerInfoQuery.insertLeadData(request)
                            .get("queryString");

            try (PreparedStatement ps =
                         connection.prepareStatement(
                                 leadQuery,
                                 new String[]{"LEAD_ID"})) {

                ps.setLong(1, request.getLEAD_AVENUE_ID());
ps.setLong(2, branchId);
ps.setString(3, request.getCUSTOMER_NAME());
ps.setString(4, request.getCONTACT_NO());
ps.setString(5, request.getEMAIL());
ps.setString(6, request.getCURRENT_ADDRESS());
ps.setString(7, request.getCURRENT_CITY());
ps.setString(8, request.getCNIC());

// Resolved ACCOUNT_ID (ETB) or NULL (NTB)
if (accountId != null) {
    ps.setLong(9, accountId);
} else {
    ps.setNull(9, Types.BIGINT);
}

// Every new lead starts Under Follow Up.
ps.setLong(10, 3L);
ps.setInt(11, isSubmitted);
ps.setLong(12, request.getCREATED_BY());
ps.setString(13, request.getREMARKS());

                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new SQLException("Lead insertion failed");
                }

                try (ResultSet keys = ps.getGeneratedKeys()) {

                    if (!keys.next()) {
                        throw new SQLException(
                                "Unable to retrieve generated LEAD_ID");
                    }

                    generatedLeadId = keys.getLong(1);
                }
            }

            // =========================================
            // STEP 5: INSERT CUSTOMER VISIT REPORT
            // =========================================

            String reportQuery =
                    customerInfoQuery.insertCustomerData(request)
                            .get("queryString");

            try (PreparedStatement ps =
                         connection.prepareStatement(
                                 reportQuery,
                                 new String[]{"REPORT_ID"})) {

                ps.setLong(1, generatedLeadId);

                
                ps.setNull(2, Types.TIMESTAMP);
                

                ps.setObject(3, request.getCUSTOMER_TYPE_ID());
                ps.setObject(4, request.getBUSINESS_TYPE_ID());
                ps.setObject(5, request.getCUSTOMER_CATEGORY_ID());
                ps.setObject(6, request.getVISIT_PURPOSE_ID());
                ps.setObject(7, request.getPERSONS_VISITING_ID());
                ps.setObject(8, request.getCLASSIFICATION_ID());

                ps.setString(9, request.getINDUSTRY_SECTOR());
                ps.setString(10, request.getKEY_PERSONS_MET());
                ps.setString(11, request.getBANKING_WITH());
                ps.setString(12, request.getOTHER_BANKS_FACILITIES());
                ps.setString(13, request.getPREMISES_ADDRESS());
                ps.setString(14, request.getNEXT_VISIT_DEPT());
                ps.setString(15, request.getNEXT_VISIT_OFFICIALS());
                ps.setString(16, request.getKEY_SUPPLIER());
                ps.setString(17, request.getKEY_BUYER());
                ps.setString(18, request.getVISIT_SUMMARY());
                ps.setString(19, request.getREFERRAL_NAME());
                ps.setString(20, request.getREFERRAL_NUMBER());

                int rows = ps.executeUpdate();

                if (rows != 1) {
                    throw new SQLException(
                            "Customer visit report insertion failed");
                }

                try (ResultSet keys = ps.getGeneratedKeys()) {

                    if (!keys.next()) {
                        throw new SQLException(
                                "Unable to retrieve generated REPORT_ID");
                    }

                    generatedReportId = keys.getLong(1);
                }
            }
        }

        // =========================================
        // STEP 6: COMMIT TRANSACTION
        // =========================================

        connection.commit();

        logger.infof(
                "Customer Information transaction committed. LEAD_ID: %d, IS_SUBMITTED: %d",
                generatedLeadId,
                isSubmitted);

        customerInfoResponseDTO response =
                new customerInfoResponseDTO();

        response.setLEAD_ID(generatedLeadId);
        response.setREPORT_ID(generatedReportId);
        response.setLEAD_AVENUE_ID(request.getLEAD_AVENUE_ID());

        return response;

    } catch (Exception e) {

        if (connection != null) {
            try {
                connection.rollback();
                logger.error("Customer Information transaction rolled back");
            } catch (SQLException rollbackException) {
                e.addSuppressed(rollbackException);
            }
        }

        logger.error("Customer Information database operation failed", e);

        throw e;

    } finally {

        if (connection != null) {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException closeException) {
                logger.error("Database connection cleanup failed", closeException);
            }
        }
    }
}


public List<custInfoSearchResponseDTO> searchCustomerInformation(custInfoSearchRequestDTO request) throws Exception {

    logger.info("Starting Customer Information search");

    List<custInfoSearchResponseDTO> results = new ArrayList<>();

    boolean hasFilter =
            (request.getCUSTOMER_NAME() != null
                    && !request.getCUSTOMER_NAME().trim().isEmpty())
            || request.getLEAD_ID() != null
            || (request.getCNIC() != null
                    && !request.getCNIC().trim().isEmpty())
            || request.getSTATUS_ID() != null
            || (request.getCONTACT_NO() != null
                    && !request.getCONTACT_NO().trim().isEmpty());

    if (!hasFilter) {
        throw new IllegalArgumentException(
                "At least one search filter is required"
        );
    }

    String query = custInfoSearchQuery
            .getCustInfoSearchQry(request)
            .get("queryString");

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        int index = 1;

        if (request.getBRANCH_CODE() == null
        || request.getBRANCH_CODE().isBlank()) {

            throw new IllegalArgumentException("Branch code is required for customer search");
}

statement.setString(index++, request.getBRANCH_CODE());

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {
            statement.setString(
                    index++,
                    "%" + request.getCUSTOMER_NAME().trim() + "%"
            );
        }

        if (request.getLEAD_ID() != null) {
            statement.setInt(index++, request.getLEAD_ID());
        }

        if (request.getCNIC() != null
                && !request.getCNIC().trim().isEmpty()) {
            statement.setString(index++, request.getCNIC().trim());
        }

        if (request.getSTATUS_ID() != null) {
            statement.setInt(index++, request.getSTATUS_ID());
        }

        if (request.getCONTACT_NO() != null
                && !request.getCONTACT_NO().trim().isEmpty()) {
            statement.setString(index++, request.getCONTACT_NO().trim());
        }

        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                
custInfoSearchResponseDTO response =
        new custInfoSearchResponseDTO();

response.setLEAD_ID(rs.getLong("LEAD_ID"));
response.setREPORT_ID(rs.getLong("REPORT_ID"));

response.setLEAD_AVENUE(
        rs.getString("LEAD_AVENUE")
);

response.setBRANCH_CODE(rs.getString("BRANCH_CODE"));

response.setCUSTOMER_NAME(rs.getString("CUSTOMER_NAME"));
response.setCONTACT_NO(rs.getString("CONTACT_NO"));
response.setEMAIL(rs.getString("EMAIL"));
response.setCURRENT_ADDRESS(rs.getString("CURRENT_ADDRESS"));
response.setCURRENT_CITY(rs.getString("CURRENT_CITY"));
response.setREMARKS(rs.getString("REMARKS"));

Timestamp visitTimestamp = rs.getTimestamp("VISIT_DATETIME");

if (visitTimestamp != null) {
    response.setVISIT_DATETIME(
            visitTimestamp.toLocalDateTime()
    );
}

response.setBUSINESS_TYPE(rs.getString("BUSINESS_TYPE"));
response.setCUSTOMER_CATEGORY(rs.getString("CUSTOMER_CATEGORY"));
response.setVISIT_PURPOSE(rs.getString("VISIT_PURPOSE"));
response.setPERSONS_VISITING(rs.getString("PERSONS_VISITING"));
response.setCUSTOMER_TYPE(rs.getString("CUSTOMER_TYPE"));

response.setBANKING_WITH(rs.getString("BANKING_WITH"));
response.setKEY_PERSONS_MET(rs.getString("KEY_PERSONS_MET"));
response.setACCOUNT_NUMBER(rs.getString("ACCOUNT_NUMBER"));
response.setOTHER_BANKS_FACILITIES(
        rs.getString("OTHER_BANKS_FACILITIES")
);
response.setPREMISES_ADDRESS(rs.getString("PREMISES_ADDRESS"));
response.setINDUSTRY_SECTOR(rs.getString("INDUSTRY_SECTOR"));

response.setCLASSIFICATION(rs.getString("CLASSIFICATION"));

response.setNEXT_VISIT_DEPT(rs.getString("NEXT_VISIT_DEPT"));
response.setNEXT_VISIT_OFFICIALS(rs.getString("NEXT_VISIT_OFFICIALS"));

response.setKEY_SUPPLIER(rs.getString("KEY_SUPPLIER"));
response.setKEY_BUYER(rs.getString("KEY_BUYER"));
response.setREFERRAL_NAME(rs.getString("REFERRAL_NAME"));
response.setREFERRAL_NUMBER(rs.getString("REFERRAL_NUMBER"));
response.setVISIT_SUMMARY(rs.getString("VISIT_SUMMARY"));

response.setSTATUS(rs.getString("STATUS"));

response.setCNIC(rs.getString("CNIC"));
response.setACCOUNT_TITLE(rs.getString("ACCOUNT_TITLE"));

results.add(response);

            }
        }
    }

   logger.info("Customer Information search completed successfully");


    return results;
}

private Integer getNullableInteger(
        ResultSet rs, String column) throws SQLException {

    int value = rs.getInt(column);
    return rs.wasNull() ? null : value;
}

private Long getNullableLong(
        ResultSet rs, String column) throws SQLException {

    long value = rs.getLong(column);
    return rs.wasNull() ? null : value;
}



public List<searchActivityResponseDTO> searchActivityLeads(searchActivityRequestDTO request) throws Exception {

         logger.info("Starting Lead Activity search");

    List<searchActivityResponseDTO> results = new ArrayList<>();

    // =========================================
    // STEP 1: VALIDATE SEARCH FILTERS
    // =========================================

    if (request == null) {
        throw new IllegalArgumentException(
                "Search request cannot be empty"
        );
    }

    if (request.getBRANCH_ID() == null) {
    throw new IllegalArgumentException(
            "Branch ID is required for activity search"
    );
}

    // =========================================
    // STEP 2: GET DYNAMIC SQL QUERY
    // =========================================

    String query = activitySearchQuery
            .getActivitySearchQry(request)
            .get("queryString");

    // =========================================
    // STEP 3: EXECUTE QUERY AND BIND PARAMETERS
    // =========================================

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement =
                 connection.prepareStatement(query)) {

        int index = 1;

        if (request.getBRANCH_ID() == null) {
    throw new IllegalArgumentException(
            "Branch ID is required for activity search"
    );
}

statement.setInt(index++, request.getBRANCH_ID());

        if (request.getLEAD_AVENUE_ID() != null) {
            statement.setLong(
                    index++,
                    request.getLEAD_AVENUE_ID()
            );
        }

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {

            statement.setString(
                    index++,
                    "%" + request.getCUSTOMER_NAME().trim() + "%"
            );
        }

        /*if (request.getBRANCH_CODE() != null
                && !request.getBRANCH_CODE().trim().isEmpty()) {

            statement.setString(
                    index++,
                    request.getBRANCH_CODE().trim()
            );
        }*/

        // =========================================
        // STEP 4: READ RESULT SET
        // =========================================

        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                searchActivityResponseDTO response =
                        new searchActivityResponseDTO();

                // Lead identification
                response.setLEAD_ID(
                        rs.getLong("LEAD_ID")
                );

                // Lead creation date
                Timestamp createdTimestamp =
                        rs.getTimestamp("CREATED_AT");

                if (createdTimestamp != null) {
                    response.setCREATED_AT(
                            createdTimestamp.toLocalDateTime().toLocalDate()
                    );
                }

                // Lead avenue and assignment status
                response.setLEAD_AVENUE(
                        rs.getString("LEAD_AVENUE")
                );

                // Customer information
                response.setCUSTOMER_NAME(
                        rs.getString("CUSTOMER_NAME")
                );

                response.setCONTACT_NO(
                        rs.getString("CONTACT_NO")
                );

                response.setSTATUS(rs.getString("STATUS"));

                response.setEMAIL(
                        rs.getString("EMAIL")
                );

                response.setCURRENT_CITY(
                        rs.getString("CURRENT_CITY")
                );

                response.setCURRENT_ADDRESS(
                        rs.getString("CURRENT_ADDRESS")
                );

                // Account information
                response.setACCOUNT_NUMBER(
                        rs.getString("ACCOUNT_NUMBER")
                );

                response.setACCOUNT_TITLE(
                        rs.getString("ACCOUNT_TITLE")
                );

                // Branch information
                response.setBRANCH_NAME(
                        rs.getString("BRANCH_NAME")
                );

                // Customer visit information
                Timestamp visitTimestamp =
                        rs.getTimestamp("VISIT_DATETIME");

                if (visitTimestamp != null) {
                    response.setVISIT_DATETIME(
                            visitTimestamp.toLocalDateTime()
                    );
                }

                response.setBUSINESS_TYPE(
                        rs.getString("BUSINESS_TYPE")
                );

                response.setINDUSTRY_SECTOR(
                        rs.getString("INDUSTRY_SECTOR")
                );

                response.setCUSTOMER_CATEGORY(
                        rs.getString("CUSTOMER_CATEGORY")
                );

                response.setVISIT_PURPOSE(
                        rs.getString("VISIT_PURPOSE")
                );

                response.setPERSONS_VISITING(
                        rs.getString("PERSONS_VISITING")
                );

                response.setBANKING_WITH(
                        rs.getString("BANKING_WITH")
                );

                response.setOTHER_BANKS_FACILITIES(
                        rs.getString("OTHER_BANKS_FACILITIES")
                );

                response.setCUSTOMER_CLASSIFICATION(
                        rs.getString("CUSTOMER_CLASSIFICATION")
                );

                response.setNEXT_VISIT_DEPT(
                        rs.getString("NEXT_VISIT_DEPT")
                );

                response.setNEXT_VISIT_OFFICIALS(
                        rs.getString("NEXT_VISIT_OFFICIALS")
                );

                response.setPREMISES_ADDRESS(
                        rs.getString("PREMISES_ADDRESS")
                );

                response.setKEY_SUPPLIER(
                        rs.getString("KEY_SUPPLIER")
                );

                response.setKEY_BUYER(
                        rs.getString("KEY_BUYER")
                );

                response.setREMARKS(
                        rs.getString("REMARKS")
                );

                response.setCUSTOMER_TYPE(
        rs.getString("CUSTOMER_TYPE")
);

response.setKEY_PERSONS_MET(
        rs.getString("KEY_PERSONS_MET")
);

response.setVISIT_SUMMARY(
        rs.getString("VISIT_SUMMARY")
);

response.setREFERRAL_NAME(
        rs.getString("REFERRAL_NAME")
);

response.setREFERRAL_NUMBER(
        rs.getString("REFERRAL_NUMBER")
);

Timestamp followUpTimestamp =
        rs.getTimestamp("NEXT_FOLLOWUP_AT");

if (followUpTimestamp != null) {
    response.setNEXT_FOLLOWUP_AT(
            followUpTimestamp.toLocalDateTime()
    );
}

                results.add(response);
            }
        }
    }

    logger.info("Lead Activity search completed successfully");

    return results;
}


public insertActivityResponseDTO insertActivity(
        insertActivityRequestDTO request) throws Exception {

        logger.info("Starting Lead Activity creation in database");

    if (request == null) {
        throw new IllegalArgumentException("Request cannot be empty");
    }

    if (request.getLEAD_ID() == null) {
        throw new IllegalArgumentException("LEAD_ID is required");
    }

    if (request.getNEW_STATUS_ID() == null) {
        throw new IllegalArgumentException("NEW_STATUS_ID is required");
    }

    Connection connection = null;

    try {
        connection = datasources.getTieUpConnection();
        connection.setAutoCommit(false);

        // =========================================
        // STEP 1: FETCH LEAD INFORMATION
        // =========================================

        
// =========================================
// STEP 1: FETCH LEAD INFORMATION
// =========================================

if (request.getBRANCH_ID() == null) {
    throw new IllegalArgumentException(
            "Branch ID is required"
    );
}

String leadQuery =
        "SELECT l.LEAD_AVENUE_ID, " +
        "l.ACCOUNT_ID, " +
        "l.STATUS_ID, " +
        "l.BRANCH_ID, " +
        "a.ACCOUNT_NUMBER, " +
        "a.ACCOUNT_TITLE " +
        "FROM LMS.LEADS l " +
        "LEFT JOIN LMS.ACCOUNTS a " +
        "ON l.ACCOUNT_ID = a.ID " +
        "WHERE l.LEAD_ID = ? AND l.BRANCH_ID = ?";

Long leadAvenueId;
Long existingAccountId;
Long currentStatusId;
String existingAccountNumber;
String existingAccountTitle;
Integer leadBranchId;

try (PreparedStatement ps =
             connection.prepareStatement(leadQuery)) {

    ps.setLong(1, request.getLEAD_ID());
    ps.setLong(2,request.getBRANCH_ID());

    try (ResultSet rs = ps.executeQuery()) {

        // Case 1: Lead does not exist
        if (!rs.next()) {
            throw new jakarta.ws.rs.NotFoundException(
                    "Lead not found: " + request.getLEAD_ID()
            );
        }

        leadAvenueId = rs.getLong("LEAD_AVENUE_ID");

Long accountIdValue = rs.getLong("ACCOUNT_ID");
existingAccountId = rs.wasNull() ? null : accountIdValue;
currentStatusId = rs.getLong("STATUS_ID");
existingAccountNumber = rs.getString("ACCOUNT_NUMBER");
existingAccountTitle = rs.getString("ACCOUNT_TITLE");

Integer branchId = rs.getInt("BRANCH_ID");
leadBranchId = rs.wasNull() ? null : branchId;
    }
}

// Case 2: Lead exists, but belongs to another branch
if (leadBranchId == null
        || !leadBranchId.equals(request.getBRANCH_ID())) {

    throw new jakarta.ws.rs.ForbiddenException(
            "You are not authorized to add an activity to this lead"
    );
}
// =========================================
// VALIDATE LEAD STATUS AND AVENUE
// =========================================

// Only these lead statuses are valid.
if (!Long.valueOf(1L).equals(currentStatusId) &&
        !Long.valueOf(2L).equals(currentStatusId) &&
        !Long.valueOf(3L).equals(currentStatusId) &&
         !Long.valueOf(21L).equals(currentStatusId)
) {

    throw new IllegalArgumentException(
            "Invalid current lead status");
}

// Only these lead avenues are supported for conversion.
if (!Long.valueOf(1L).equals(leadAvenueId) &&
        !Long.valueOf(3L).equals(leadAvenueId)) {

    throw new IllegalArgumentException(
            "Only NTB and ETB leads can be converted into clients");
}

// A lead already converted or closed cannot be allowed to create activity
if (Long.valueOf(2L).equals(currentStatusId)) {

    throw new IllegalArgumentException(
            "This lead is already converted into a client. No further activities are allowed.");
}

if (Long.valueOf(1L).equals(currentStatusId)) {

    throw new IllegalArgumentException(
            "This lead is already closed. No further activities are allowed.");
}

Long requestedStatusId = request.getNEW_STATUS_ID();

if (requestedStatusId == null ||
        (!Long.valueOf(1L).equals(requestedStatusId) &&
         !Long.valueOf(2L).equals(requestedStatusId) &&
         !Long.valueOf(21L).equals(requestedStatusId))) {

    throw new IllegalArgumentException(
            "Invalid activity status. Allowed statuses are Closed, Convert To Client and Under Follow Up."
    );
}




        // =========================================
        // STEP 2: DETERMINE ACCOUNT DETAILS
        // =========================================

        // =========================================
// STEP 2: DETERMINE ACCOUNT DETAILS
// =========================================

String convertedAccountNo = null;
String convertedAccountTitle = null;

Long newAccountId = existingAccountId;

// A conversion occurs when the lead moves
// from Under Follow Up (3) to Converted (2).
boolean isConversion =
        (Long.valueOf(3L).equals(currentStatusId) ||
         Long.valueOf(21L).equals(currentStatusId)) &&
        Long.valueOf(2L).equals(request.getNEW_STATUS_ID());

if (isConversion) {

    
if (Long.valueOf(1L).equals(leadAvenueId)) {

    // NTB CONVERSION:
    // Fetch existing account details from LMS.ACCOUNTS.

    convertedAccountNo =
            request.getCONVERTED_ACCOUNT_NO();

    if (convertedAccountNo == null ||
            convertedAccountNo.isBlank()) {

        throw new IllegalArgumentException(
                "Account number is required for NTB conversion");
    }

    convertedAccountNo = convertedAccountNo.trim();

    String accountLookupSql =
            "SELECT ID, ACCOUNT_NUMBER, ACCOUNT_TITLE " +
            "FROM LMS.ACCOUNTS " +
            "WHERE ACCOUNT_NUMBER = ?";

    // STEP 1: Fetch account ID, number and title.

    try (PreparedStatement ps =
                 connection.prepareStatement(accountLookupSql)) {

        ps.setString(1, convertedAccountNo);

        try (ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new IllegalArgumentException(
                        "Account does not exist.");
            }

            newAccountId = rs.getLong("ID");
            convertedAccountNo = rs.getString("ACCOUNT_NUMBER");
            convertedAccountTitle = rs.getString("ACCOUNT_TITLE");

            if (convertedAccountTitle == null ||
                    convertedAccountTitle.isBlank()) {

                throw new IllegalArgumentException(
                        "Account title is not available for this account number.");
            }
        }
    }

    // STEP 2: Check whether account is assigned to another lead.

    String duplicateAccountQuery =
            "SELECT LEAD_ID " +
            "FROM LMS.LEADS " +
            "WHERE ACCOUNT_ID = ? " +
            "AND LEAD_ID <> ? " +
            "FETCH FIRST 1 ROW ONLY";

    try (PreparedStatement duplicatePs =
                 connection.prepareStatement(duplicateAccountQuery)) {

        duplicatePs.setLong(1, newAccountId);
        duplicatePs.setLong(2, request.getLEAD_ID());

        try (ResultSet duplicateRs = duplicatePs.executeQuery()) {

            if (duplicateRs.next()) {
                throw new IllegalArgumentException(
                        "This account number is already assigned to another lead. " +
                        "Please enter a different account number."
                );
            }
        }
    }

} else if (Long.valueOf(3L).equals(leadAvenueId)) {
        // ETB CONVERSION: Use the already-linked account.
// ETB CONVERSION:
    // Validate the account number entered by the user
    // against the account already linked to this lead.

    if (existingAccountId == null ||
            existingAccountNumber == null ||
            existingAccountTitle == null) {

        throw new SQLException(
                "Existing ETB account details are missing");
    }

    String enteredAccountNumber =
            request.getCONVERTED_ACCOUNT_NO();

    if (enteredAccountNumber == null ||
            enteredAccountNumber.isBlank()) {

        throw new IllegalArgumentException(
                "Please enter the linked account number");
    }

    enteredAccountNumber = enteredAccountNumber.trim();

    if (!enteredAccountNumber.equals(existingAccountNumber.trim())) {

        throw new IllegalArgumentException(
                "The entered account number does not match the account linked to this lead");
    }

    

    // Use the authoritative account details from DB2.
    // Do not create another account or change ACCOUNT_ID.

    convertedAccountNo = existingAccountNumber;
    convertedAccountTitle = existingAccountTitle;

    newAccountId = existingAccountId;

    } else {
        throw new IllegalArgumentException(
                "Unsupported lead avenue");
    }

} else if (leadAvenueId == 3L && existingAccountId != null) {

    // Ordinary ETB activity: retain existing account details.
    convertedAccountNo = existingAccountNumber;
    convertedAccountTitle = existingAccountTitle;
}
        // =========================================
        // STEP 3: INSERT ACTIVITY
        // =========================================

        String insertQuery = activityInsertQuery
                .insertActivityData(request)
                .get("queryString");

        Long generatedActivityId;

        try (PreparedStatement ps =
                     connection.prepareStatement(
                             insertQuery,
                             new String[]{"ACTIVITY_ID"})) {

            int i = 1;

            ps.setLong(i++, request.getLEAD_ID());

            if (request.getACTIVITY_DATETIME() != null) {
                ps.setTimestamp(
                        i++,
                        Timestamp.valueOf(
                                request.getACTIVITY_DATETIME()
                        )
                );
            } else {
                ps.setNull(i++, Types.TIMESTAMP);
            }

            ps.setObject(i++, request.getACTIVITY_TYPE_ID());
            ps.setString(i++, request.getACTION_RESULT());
            ps.setObject(i++, request.getNEW_STATUS_ID());
            ps.setObject(i++, request.getCLOSE_REMARK_ID());
            ps.setString(i++, request.getREASONING());
            ps.setString(i++, request.getCOMMENT_TEXT());

            // Account details resolved by the backend
           if (isConversion) {
    ps.setString(i++, convertedAccountNo);
} else {
    ps.setNull(i++, Types.VARCHAR);
}

            ps.setObject(i++, request.getNEXT_ACTION_ID());

            if (request.getNEXT_FOLLOWUP_AT() != null) {
                ps.setTimestamp(
                        i++,
                        Timestamp.valueOf(
                                request.getNEXT_FOLLOWUP_AT()
                        )
                );
            } else {
                ps.setNull(i++, Types.TIMESTAMP);
            }

            ps.setObject(i++, request.getCREATED_BY());

            if (isConversion) {
    ps.setString(i++, convertedAccountTitle);
} else {
    ps.setNull(i++, Types.VARCHAR);
}

            int insertedRows = ps.executeUpdate();

            if (insertedRows != 1) {
                throw new SQLException("Activity insertion failed");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {

                if (!generatedKeys.next()) {
                    throw new SQLException(
                            "Could not retrieve generated ACTIVITY_ID"
                    );
                }

                generatedActivityId = generatedKeys.getLong(1);
            }
        }


// =========================================
// UPDATE CUSTOMER VISIT DATETIME
// USING THE LATEST ACTIVITY DATETIME
// =========================================

if (request.getACTIVITY_DATETIME() == null) {
    throw new IllegalArgumentException(
            "Activity date and time are required."
    );
}

String updateVisitDateTimeSql =
        "UPDATE LMS.CUSTOMER_VISIT_REPORTS " +
        "SET VISIT_DATETIME = ? " +
        "WHERE LEAD_ID = ?";

try (PreparedStatement visitPs =
             connection.prepareStatement(updateVisitDateTimeSql)) {

    visitPs.setTimestamp(
            1,
            Timestamp.valueOf(request.getACTIVITY_DATETIME())
    );

    visitPs.setLong(2, request.getLEAD_ID());

    int updatedRows = visitPs.executeUpdate();

    if (updatedRows != 1) {
        throw new SQLException(
                "Unable to update visit date and time for this lead."
        );
    }
}



        // =========================================
// STEP 4: UPDATE LEADS TABLE
// =========================================

String updateLeadQuery;

if (isConversion) {

    // =========================================
    // CONVERSION: NTB OR ETB -> ETB CLIENT
    // =========================================

    if (newAccountId == null) {
        throw new SQLException(
                "Account ID is missing during client conversion"
        );
    }

    updateLeadQuery =
        "UPDATE LMS.LEADS " +
        "SET STATUS_ID = ?, " +
        "LEAD_AVENUE_ID = 3, " +
        "ACCOUNT_ID = ? " +
        "WHERE LEAD_ID = ? " +
        "AND BRANCH_ID = ? " +
        "AND STATUS_ID IN (3, 21) " +
        "AND LEAD_AVENUE_ID IN (1, 3)";

    try (PreparedStatement ps =
                 connection.prepareStatement(updateLeadQuery)) {

        ps.setLong(1, request.getNEW_STATUS_ID());
        ps.setLong(2, newAccountId);
        ps.setLong(3, request.getLEAD_ID());
        ps.setLong(4, leadBranchId);

        if (ps.executeUpdate() != 1) {
            throw new SQLException(
                    "Failed to convert lead into an ETB client"
            );
        }
    }

} else {

    // =========================================
    // NORMAL ACTIVITY: UPDATE STATUS ONLY
    // =========================================

     if (Long.valueOf(1L).equals(request.getNEW_STATUS_ID())) {

    // Closed lead: release its account for future leads.
    updateLeadQuery =
        "UPDATE LMS.LEADS " +
        "SET STATUS_ID = ?, ACCOUNT_ID = NULL " +
        "WHERE LEAD_ID = ? AND BRANCH_ID = ?";

} else {

    // Other activities: retain existing account association.
    updateLeadQuery =
        "UPDATE LMS.LEADS " +
        "SET STATUS_ID = ? " +
        "WHERE LEAD_ID = ? AND BRANCH_ID = ?";
}

try (PreparedStatement ps =
         connection.prepareStatement(updateLeadQuery)) {

    ps.setLong(1, request.getNEW_STATUS_ID());
    ps.setLong(2, request.getLEAD_ID());
    ps.setLong(3, leadBranchId);

    if (ps.executeUpdate() != 1) {
        throw new SQLException(
            "Failed to update lead status"
        );
    }
}
}

        // =========================================
        // STEP 5: COMMIT BOTH OPERATIONS
        // =========================================

        connection.commit();

        logger.info("Lead Activity transaction committed successfully");

        insertActivityResponseDTO response =
                new insertActivityResponseDTO();

        response.setACTIVITY_ID(generatedActivityId);

        logger.info("Lead Activity creation completed successfully");

        return response;

    } catch (Exception e) {

        if (connection != null) {
            try {
                connection.rollback();
            } catch (SQLException rollbackException) {

                logger.errorf("Lead Activity creation failed. Exception: %s",e.getClass().getSimpleName());
                e.addSuppressed(rollbackException);
            }
        }

        throw e;

    } finally {

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
                // Connection cleanup
            }
        }
    }
}

public List<viewReportResponseDTO> getViewReport(
        viewReportRequestDTO request) throws Exception {

            logger.info("Starting View Report database operations");

    if (request == null) {
        throw new IllegalArgumentException(
                "View report request cannot be empty"
        );
    }
    // Validate BRANCH_CODE if provided
if (request.getBRANCH_CODE() != null
        && !request.getBRANCH_CODE().trim().isEmpty()) {

    String validateBranchQuery =
            "SELECT 1 FROM LMS.BRANCHES WHERE BRANCH_CODE = ?";

    try (Connection validationConnection =
                 datasources.getTieUpConnection();
         PreparedStatement validationStatement =
                 validationConnection.prepareStatement(validateBranchQuery)) {

        validationStatement.setString(
                1,
                request.getBRANCH_CODE().trim()
        );

        try (ResultSet validationResult =
                     validationStatement.executeQuery()) {

            if (!validationResult.next()) {
                throw new jakarta.ws.rs.BadRequestException(
                        "Invalid BRANCH_CODE: "
                                + request.getBRANCH_CODE()
                );
            }
        }
    }
}

    // At least one filter must be provided
    boolean hasFilter =
            request.getLEAD_AVENUE_ID() != null
            || request.getSTATUS_ID() != null
            || request.getIS_SUBMITTED() != null
            || (request.getCUSTOMER_NAME() != null
                    && !request.getCUSTOMER_NAME().trim().isEmpty())
            || (request.getBRANCH_CODE() != null
                    && !request.getBRANCH_CODE().trim().isEmpty())
            || (request.getCONTACT_NO() != null
                    && !request.getCONTACT_NO().trim().isEmpty())
            || (request.getCNIC() != null
                    && !request.getCNIC().trim().isEmpty())
            || request.getLEAD_ID() != null
            || request.getDateFrom() != null
            || request.getDateTo() != null;

    if (!hasFilter) {
        throw new IllegalArgumentException(
                "At least one search filter is required"
        );
    }

    // Get the dynamic SQL query
    String query = viewReportQuery
            .getviewReportQry(request)
            .get("queryString");

    List<viewReportResponseDTO> results = new ArrayList<>();

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement =
                 connection.prepareStatement(query)) {

        int index = 1;

        // Bind parameters in exactly the same order as the query builder
        if (request.getLEAD_AVENUE_ID() != null) {
            statement.setLong(
                    index++,
                    request.getLEAD_AVENUE_ID()
            );
        }

        if (request.getSTATUS_ID() != null) {
            statement.setInt(
                    index++,
                    request.getSTATUS_ID()
            );
        }

        if (request.getIS_SUBMITTED() != null) {
    statement.setInt(
            index++,
            request.getIS_SUBMITTED()
    );
}

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {
            statement.setString(
                    index++,
                    "%" + request.getCUSTOMER_NAME().trim() + "%"
            );
        }

        if (request.getBRANCH_CODE() != null
                && !request.getBRANCH_CODE().trim().isEmpty()) {
            statement.setString(
                    index++,
                    request.getBRANCH_CODE().trim()
            );
        }

        if (request.getCONTACT_NO() != null
                && !request.getCONTACT_NO().trim().isEmpty()) {
            statement.setString(
                    index++,
                    request.getCONTACT_NO().trim()
            );
        }

        if (request.getCNIC() != null
                && !request.getCNIC().trim().isEmpty()) {
            statement.setString(
                    index++,
                    request.getCNIC().trim()
            );
        }

        if (request.getLEAD_ID() != null) {
            statement.setInt(
                    index++,
                    request.getLEAD_ID()
            );
        }

        if (request.getDateFrom() != null) {
            statement.setTimestamp(
            index++,
            Timestamp.valueOf(
                    request.getDateFrom().atStartOfDay()
            )
        );
}

        if (request.getDateTo() != null) {
            statement.setTimestamp(
            index++,
            Timestamp.valueOf(
                    request.getDateTo().plusDays(1).atStartOfDay()
            )
        );
}

        // Read the report records
        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                viewReportResponseDTO response =new viewReportResponseDTO();

                response.setLEAD_ID(rs.getLong("LEAD_ID"));

                response.setINITIATOR_BRANCH_CODE(
        rs.getString("INITIATOR_BRANCH_CODE")
);

response.setSTATUS(
        rs.getString("STATUS")
);

response.setCONVERTED_ACCOUNT_NUMBER(
        rs.getString("CONVERTED_ACCOUNT_NUMBER")
);

response.setCREATED_BY(
        rs.getString("CREATED_BY_NAME")
);

response.setASSIGN_BRANCH_CODE(
    rs.getString("ASSIGN_BRANCH_CODE")
);

response.setASSIGN_ZONE(
    rs.getString("ASSIGN_ZONE")
);

                Timestamp createdAt =
                        rs.getTimestamp("CREATED_AT");

                if (createdAt != null) {
                    response.setCREATED_AT(
                            createdAt.toLocalDateTime().toLocalDate()
                    );
                }

                response.setLEAD_AVENUE(
                        rs.getString("LEAD_AVENUE")
                );

                response.setCUSTOMER_NAME(
                        rs.getString("CUSTOMER_NAME")
                );

                response.setBRANCH_NAME(
                        rs.getString("BRANCH_NAME")
                );

                response.setREMARKS(
                        rs.getString("REMARKS")
                );

                response.setACCOUNT_NUMBER(
                        rs.getString("ACCOUNT_NUMBER")
                );

                response.setACCOUNT_TITLE(
                        rs.getString("ACCOUNT_TITLE")
                );

                response.setCURRENT_CITY(
                        rs.getString("CURRENT_CITY")
                );

                response.setEMAIL(
                        rs.getString("EMAIL")
                );

                response.setCURRENT_ADDRESS(
                        rs.getString("CURRENT_ADDRESS")
                );

                response.setCONTACT_NO(
                        rs.getString("CONTACT_NO")
                );

                response.setBUSINESS_TYPE(
                        rs.getString("BUSINESS_TYPE")
                );

                response.setINDUSTRY_SECTOR(
                        rs.getString("INDUSTRY_SECTOR")
                );

                response.setCUSTOMER_CATEGORY(
                        rs.getString("CUSTOMER_CATEGORY")
                );

                response.setVISIT_PURPOSE(
                        rs.getString("VISIT_PURPOSE")
                );

                response.setPERSONS_VISITING(
                        rs.getString("PERSONS_VISITING")
                );

                response.setBANKING_WITH(
                        rs.getString("BANKING_WITH")
                );

                response.setOTHER_BANKS_FACILITIES(
                        rs.getString("OTHER_BANKS_FACILITIES")
                );

                response.setCUSTOMER_CLASSIFICATION(
                        rs.getString("CUSTOMER_CLASSIFICATION")
                );

                response.setNEXT_VISIT_DEPT(
                        rs.getString("NEXT_VISIT_DEPT")
                );

                response.setNEXT_VISIT_OFFICIALS(
                        rs.getString("NEXT_VISIT_OFFICIALS")
                );

                response.setPREMISES_ADDRESS(
                        rs.getString("PREMISES_ADDRESS")
                );

                response.setKEY_SUPPLIER(
                        rs.getString("KEY_SUPPLIER")
                );

                response.setKEY_BUYER(
                        rs.getString("KEY_BUYER")
                );

                Timestamp visitDate =
                        rs.getTimestamp("VISIT_DATETIME");

                if (visitDate != null) {
                    response.setVISIT_DATETIME(
                            visitDate.toLocalDateTime().toLocalDate()
                    );
                }

                results.add(response);
            }
        }
    }

    logger.info("View Report database operations completed successfully");

    return results;
}

public AuthenticatedUserDTO getAuthenticatedUser(String keycloakUserId)
        throws Exception {

    String query = """
    SELECT
        U.USER_ID,
        U.ROLE_ID,
        U.BRANCH_ID,
        U.NAME,
        B.BRANCH_CODE
    FROM LMS.USERS U
    LEFT JOIN LMS.BRANCHES B
        ON U.BRANCH_ID = B.BRANCH_ID
    WHERE U.KEYCLOAK_USER_ID = ?
    """;

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        statement.setString(1, keycloakUserId);

        try (ResultSet rs = statement.executeQuery()) {

            if (!rs.next()) {
                throw new jakarta.ws.rs.NotFoundException(
                    "No database user is mapped to this Keycloak account"
                );
            }

            AuthenticatedUserDTO user = new AuthenticatedUserDTO();

            user.setUSER_ID(rs.getInt("USER_ID"));
            user.setROLE_ID(rs.getInt("ROLE_ID"));

            int branchId = rs.getInt("BRANCH_ID");
            user.setBRANCH_ID(rs.wasNull() ? null : branchId);

            user.setNAME(rs.getString("NAME"));
            user.setBRANCH_CODE(rs.getString("BRANCH_CODE"));

            return user;
        }
    }
}
public List<branchDTO> getAllBranches() throws Exception {

    logger.info("Fetching all branches from DB2");

    String query =
            "SELECT BRANCH_CODE, BRANCH_NAME " +
            "FROM LMS.BRANCHES " +
            "ORDER BY BRANCH_CODE";

    List<branchDTO> branches = new ArrayList<>();

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement =
                 connection.prepareStatement(query);
         ResultSet rs = statement.executeQuery()) {

        while (rs.next()) {

            branchDTO branch = new branchDTO();

            branch.setBRANCH_CODE(
                    rs.getString("BRANCH_CODE")
            );

            branch.setBRANCH_NAME(
                    rs.getString("BRANCH_NAME")
            );

            branches.add(branch);
        }
    }

    logger.infof("Fetched %d branches", branches.size());

    return branches;
}

}