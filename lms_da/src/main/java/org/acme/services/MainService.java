package org.acme.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.acme.connection.Datasources;
import org.acme.database.dashboardQueries.branchUserDashboardQuery;
import org.acme.database.dashboardQueries.helpDeskDashboardQuery;
import org.acme.database.loginQueries.loginQuery;
import org.acme.dtos.branchUserDashboardRequestDTO;
import org.acme.dtos.branchUserDashboardResponseDTO;
import org.acme.dtos.custInfoSearchRequestDTO;
import org.acme.dtos.custInfoSearchResponseDTO;
import org.acme.dtos.helpDeskDashboardResponseDTO;
import org.acme.dtos.leadActivityDTO;
import org.acme.dtos.loginRequestDTO;
import org.acme.dtos.loginResponseDTO;
import org.acme.database.customerInfoQueries.custInfoSearchQuery;
import org.acme.database.customerInfoQueries.customerInfoQuery;
import org.acme.dtos.customerInfoRequestDTO;
import org.acme.dtos.customerInfoResponseDTO;

import org.acme.util.Utility;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class MainService {
    @Inject
    Datasources datasources;

    @Inject
    Utility utilityObj;

    public List<loginResponseDTO> getLoginDetails(loginRequestDTO request) throws Exception {
    Map<String, String> queryMapObj =loginQuery.getLoginDetailQry(request);
    String query = queryMapObj.get("queryString");
    return fnExecuteQuery(query, request, loginResponseDTO.class);
    }

    public branchUserDashboardResponseDTO getBranchUserDashboard(
        branchUserDashboardRequestDTO request) throws Exception {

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

    // 9. Call Activities
    response.setCallActivities(
        executeActivityQuery(
            branchUserDashboardQuery
                .getCallLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

    // 10. Email Activities
    response.setEmailActivities(
        executeActivityQuery(
            branchUserDashboardQuery
                .getEmailLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

    //11. Visit Activities
    response.setVisitActivities(
        executeActivityQuery(
            branchUserDashboardQuery
                .getVisitLAQry(request)
                .get("queryString"),
            branchCode,
            activityDate
        )
    );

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

    return response;
}


public Long executeGlobalCountQuery(String query) throws Exception {

    try (Connection connection =
                 datasources.getTieUpConnection();

         PreparedStatement statement =
                 connection.prepareStatement(query)) {

        try (ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }

            return 0L;
        }
    }
}



public <T> List<T> fnExecuteQuery(String query,loginRequestDTO request,Class<T> type) throws Exception {

    List<T> listObj = new ArrayList<>();

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        // Numeric parameters
        statement.setInt(1, request.getUSER_ID());
        statement.setInt(2, request.getBRANCH_ID());

        // String parameters
        statement.setString(3, request.getPASSWORD());
        statement.setString(4, request.getROLE_NAME());

        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                T t = type.getDeclaredConstructor().newInstance();

                utilityObj.loadResultSetIntoObject(rs, t);

                listObj.add(t);
            }
        }
    }



    return listObj;
    }

    public Long executeCountQuery(String query, String branchCode) throws Exception {

    try (Connection connection =
             datasources.getTieUpConnection();

         PreparedStatement statement =
             connection.prepareStatement(query)) {

        statement.setString(1, branchCode);

        try (ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }

            return 0L;
        }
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
    }

    return result;
    }


    
public customerInfoResponseDTO insertCustomerInformation(
        customerInfoRequestDTO request) throws Exception {

    Connection connection = null;

    try {
        connection = datasources.getTieUpConnection();
        connection.setAutoCommit(false);

        // =========================================
        // STEP 1: Resolve BRANCH_ID using BRANCH_CODE
        // =========================================

        String branchQuery =
            customerInfoQuery.getBranchIdByCodeQry(request)
                .get("queryString");

        long branchId;

        try (PreparedStatement ps =
                 connection.prepareStatement(branchQuery)) {

            ps.setString(1, request.getBRANCH_CODE());

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException(
                        "Invalid BRANCH_CODE: " + request.getBRANCH_CODE()
                    );
                }

                branchId = rs.getLong("BRANCH_ID");

                if (rs.next()) {
                    throw new SQLException(
                        "Multiple branches found for BRANCH_CODE: "
                        + request.getBRANCH_CODE()
                    );
                }
            }
        }

        // =========================================
        // STEP 2: INSERT INTO LEADS
        // Retrieve generated LEAD_ID
        // =========================================

        String leadQuery =
            customerInfoQuery.insertLeadData(request)
                .get("queryString");

        long generatedLeadId;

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
            ps.setString(9, request.getACCOUNT_NUMBER());
            ps.setString(10, request.getACCOUNT_TITLE());
            ps.setLong(11, request.getSTATUS_ID());
            ps.setLong(12, request.getASSIGN_STATUS_ID());
            ps.setLong(13, request.getCREATED_BY());

            int leadRows = ps.executeUpdate();

            if (leadRows != 1) {
                throw new SQLException(
                    "Lead insertion failed"
                );
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {

                if (!generatedKeys.next()) {
                    throw new SQLException(
                        "Unable to retrieve generated LEAD_ID"
                    );
                }

                generatedLeadId = generatedKeys.getLong(1);
            }
        }

        // =========================================
        // STEP 3: INSERT INTO CUSTOMER_VISIT_REPORTS
        // Use generated LEAD_ID
        // =========================================

        String reportQuery =
            customerInfoQuery.insertCustomerData(request)
                .get("queryString");

        long generatedReportId;

        try (PreparedStatement ps =
                 connection.prepareStatement(
                     reportQuery,
                     new String[]{"REPORT_ID"})) {

            ps.setLong(1, generatedLeadId);

            if (request.getVISIT_DATETIME() != null) {
                ps.setTimestamp(
                    2,
                    java.sql.Timestamp.valueOf(
                        request.getVISIT_DATETIME().atStartOfDay()
                    )
                );
            } else {
                ps.setNull(2, Types.TIMESTAMP);
            }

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

            int reportRows = ps.executeUpdate();

            if (reportRows != 1) {
                throw new SQLException(
                    "Customer visit report insertion failed"
                );
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {

                if (!generatedKeys.next()) {
                    throw new SQLException(
                        "Unable to retrieve generated REPORT_ID"
                    );
                }

                generatedReportId = generatedKeys.getLong(1);
            }
        }

        // =========================================
        // STEP 4: COMMIT BOTH INSERTS
        // =========================================

        connection.commit();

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
            } catch (SQLException rollbackException) {
                e.addSuppressed(rollbackException);
            }
        }

        throw e;

    } finally {

        if (connection != null) {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException closeException) {
                // Connection cleanup
            }
        }
    }
}

public List<custInfoSearchResponseDTO> searchCustomerInformation(
        custInfoSearchRequestDTO request) throws Exception {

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
                response.setLEAD_AVENUE_ID(
                        rs.getLong("LEAD_AVENUE_ID")
                );

                response.setBRANCH_CODE(rs.getString("BRANCH_CODE"));
                response.setCUSTOMER_NAME(rs.getString("CUSTOMER_NAME"));
                response.setCONTACT_NO(rs.getString("CONTACT_NO"));
                response.setEMAIL(rs.getString("EMAIL"));
                response.setCURRENT_ADDRESS(rs.getString("CURRENT_ADDRESS"));
                response.setCURRENT_CITY(rs.getString("CURRENT_CITY"));

                Timestamp visitTimestamp =
                        rs.getTimestamp("VISIT_DATETIME");

                if (visitTimestamp != null) {
                    response.setVISIT_DATETIME(
                            visitTimestamp.toLocalDateTime().toLocalDate()
                    );
                }

                response.setBUSINESS_TYPE_ID(
                        getNullableInteger(rs, "BUSINESS_TYPE_ID")
                );
                response.setCUSTOMER_CATEGORY_ID(
                        getNullableInteger(rs, "CUSTOMER_CATEGORY_ID")
                );
                response.setVISIT_PURPOSE_ID(
                        getNullableInteger(rs, "VISIT_PURPOSE_ID")
                );
                response.setPERSONS_VISITING_ID(
                        getNullableInteger(rs, "PERSONS_VISITING_ID")
                );
                response.setCUSTOMER_TYPE_ID(
                        getNullableInteger(rs, "CUSTOMER_TYPE_ID")
                );

                response.setBANKING_WITH(rs.getString("BANKING_WITH"));
                response.setKEY_PERSONS_MET(rs.getString("KEY_PERSONS_MET"));
                response.setACCOUNT_NUMBER(rs.getString("ACCOUNT_NUMBER"));
                response.setOTHER_BANKS_FACILITIES(
                        rs.getString("OTHER_BANKS_FACILITIES")
                );
                response.setPREMISES_ADDRESS(
                        rs.getString("PREMISES_ADDRESS")
                );
                response.setINDUSTRY_SECTOR(rs.getString("INDUSTRY_SECTOR"));

                response.setCLASSIFICATION_ID(
                        getNullableInteger(rs, "CLASSIFICATION_ID")
                );

                response.setNEXT_VISIT_DEPT(
                        rs.getString("NEXT_VISIT_DEPT")
                );
                response.setNEXT_VISIT_OFFICIALS(
                        rs.getString("NEXT_VISIT_OFFICIALS")
                );
                response.setKEY_SUPPLIER(rs.getString("KEY_SUPPLIER"));
                response.setKEY_BUYER(rs.getString("KEY_BUYER"));
                response.setREFERRAL_NAME(rs.getString("REFERRAL_NAME"));
                response.setREFERRAL_NUMBER(rs.getString("REFERRAL_NUMBER"));
                response.setVISIT_SUMMARY(rs.getString("VISIT_SUMMARY"));

                response.setSTATUS_ID(
                        getNullableLong(rs, "STATUS_ID")
                );
                response.setASSIGN_STATUS_ID(
                        getNullableLong(rs, "ASSIGN_STATUS_ID")
                );

                response.setCNIC(rs.getString("CNIC"));
                response.setACCOUNT_TITLE(rs.getString("ACCOUNT_TITLE"));
                response.setCREATED_BY(
                        getNullableLong(rs, "CREATED_BY")
                );

                results.add(response);
            }
        }
    }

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


}
