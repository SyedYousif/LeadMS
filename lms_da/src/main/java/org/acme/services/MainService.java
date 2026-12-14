package org.acme.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.acme.connection.Datasources;
import org.acme.database.dashboardQueries.branchUserDashboardQuery;
import org.acme.database.loginQueries.loginQuery;
import org.acme.dtos.branchUserDashboardRequestDTO;
import org.acme.dtos.branchUserDashboardResponseDTO;
import org.acme.dtos.leadActivityDTO;
import org.acme.dtos.loginRequestDTO;
import org.acme.dtos.loginResponseDTO;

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
}
