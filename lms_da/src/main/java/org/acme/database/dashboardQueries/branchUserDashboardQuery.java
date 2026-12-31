package org.acme.database.dashboardQueries;
import org.acme.dtos.*;

import java.util.HashMap;
import java.util.Map;

import jakarta.enterprise.context.RequestScoped;
@RequestScoped
public class branchUserDashboardQuery {
    public static Map<String, String> getTotalGeneratedLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_GENERATED_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ?;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getTotalAssignedLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_ASSIGNED_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.STATUS_ID IN (1,2,21);
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getClosedLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_CLOSED_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.STATUS_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getConvertToClientLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_CONVERTED_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.STATUS_ID = 2;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getUnderFollowUpLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_UNDER_FOLLOW_UP_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.STATUS_ID = 21;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getNewLeadsQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_NEW_LEADS FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.LEAD_AVENUE_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getCallLAQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT l.CUSTOMER_NAME, la.ACTIVITY_DATETIME FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID JOIN LMS.LEAD_ACTIVITIES la ON l.LEAD_ID = la.LEAD_ID WHERE b.BRANCH_CODE = ? AND la.ACTIVITY_TYPE_ID = 65 AND la.ACTIVITY_DATETIME >= ? AND la.ACTIVITY_DATETIME < ?;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getEmailLAQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT l.CUSTOMER_NAME, la.ACTIVITY_DATETIME FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID JOIN LMS.LEAD_ACTIVITIES la ON l.LEAD_ID = la.LEAD_ID WHERE b.BRANCH_CODE = ? AND la.ACTIVITY_TYPE_ID = 66 AND la.ACTIVITY_DATETIME >= ? AND la.ACTIVITY_DATETIME < ?;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getVisitLAQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT l.CUSTOMER_NAME, la.ACTIVITY_DATETIME FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID JOIN LMS.LEAD_ACTIVITIES la ON l.LEAD_ID = la.LEAD_ID WHERE b.BRANCH_CODE = ? AND la.ACTIVITY_TYPE_ID = 67 AND la.ACTIVITY_DATETIME >= ? AND la.ACTIVITY_DATETIME < ?;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getGraphNTBQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.LEAD_AVENUE_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getGraphETBQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.LEAD_AVENUE_ID = 3;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getGraphEmployeeQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.LEAD_AVENUE_ID = 2;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

     public static Map<String, String> getGraphVendorQry(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l JOIN LMS.BRANCHES b ON l.BRANCH_ID = b.BRANCH_ID WHERE b.BRANCH_CODE = ? AND l.LEAD_AVENUE_ID = 8;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

}
