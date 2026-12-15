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
import org.acme.dtos.helpDeskDashboardResponseDTO;
import org.acme.dtos.leadActivityDTO;
import org.acme.dtos.loginRequestDTO;
import org.acme.dtos.loginResponseDTO;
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

        Map<String, String> queryMap =
                customerInfoQuery.insertCustomerData(request);

        String query = queryMap.get("queryString");

        try (Connection connection = datasources.getTieUpConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, request.getLEAD_ID());

            if (request.getVISIT_DATETIME() != null) {
                statement.setDate(
                    2,
                    java.sql.Date.valueOf(request.getVISIT_DATETIME())
                );
            } else {
                statement.setNull(2, java.sql.Types.DATE);
            }

            statement.setObject(3, request.getCUSTOMER_TYPE_ID());
            statement.setObject(4, request.getBUSINESS_TYPE_ID());
            statement.setObject(5, request.getCUSTOMER_CATEGORY_ID());
            statement.setObject(6, request.getVISIT_PURPOSE_ID());
            statement.setObject(7, request.getPERSONS_VISITING_ID());
            statement.setObject(8, request.getCLASSIFICATION_ID());

            statement.setString(9, request.getINDUSTRY_SECTOR());
            statement.setString(10, request.getKEY_PERSONS_MET());
            statement.setString(11, request.getBANKING_WITH());
            statement.setString(12, request.getOTHER_BANKS_FACILITIES());
            statement.setString(13, request.getPREMISES_ADDRESS());
            statement.setString(14, request.getNEXT_VISIT_DEPT());
            statement.setString(15, request.getNEXT_VISIT_OFFICIALS());
            statement.setString(16, request.getKEY_SUPPLIER());
            statement.setString(17, request.getKEY_BUYER());
            statement.setString(18, request.getVISIT_SUMMARY());
            statement.setString(19, request.getREFERRAL_NAME());
            statement.setString(20, request.getREFERRAL_NUMBER());

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted == 0) {
                throw new Exception("Customer information was not inserted");
            }

            customerInfoResponseDTO response =
                    new customerInfoResponseDTO();

            response.setLEAD_ID(request.getLEAD_ID());
            response.setLEAD_AVENUE_ID(request.getLEAD_AVENUE_ID());

            return response;
        }   
    }

}
