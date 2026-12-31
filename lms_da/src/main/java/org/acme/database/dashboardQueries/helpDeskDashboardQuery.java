package org.acme.database.dashboardQueries;
import org.acme.dtos.*;

import java.util.HashMap;
import java.util.Map;

import jakarta.enterprise.context.RequestScoped;
@RequestScoped
public class helpDeskDashboardQuery {
    public static Map<String, String> getTotalGeneratedLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_GENERATED_LEADS FROM LMS.LEADS l;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getTotalAssignedLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_ASSIGNED_LEADS FROM LMS.LEADS l WHERE l.STATUS_ID IN (1,2,21);
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getClosedLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_CLOSED_LEADS FROM LMS.LEADS l WHERE l.STATUS_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getConvertToClientLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_CONVERTED_LEADS FROM LMS.LEADS l WHERE l.STATUS_ID = 2;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getUnderFollowUpLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_UNDER_FOLLOW_UP_LEADS FROM LMS.LEADS l WHERE l.STATUS_ID = 21;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getNewLeadsQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) AS TOTAL_NEW_LEADS FROM LMS.LEADS l WHERE l.LEAD_AVENUE_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }


    public static Map<String, String> getGraphNTBQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l WHERE l.LEAD_AVENUE_ID = 1;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

    public static Map<String, String> getGraphETBQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l WHERE l.LEAD_AVENUE_ID = 3;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

     public static Map<String, String> getGraphEmployeeQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l WHERE l.LEAD_AVENUE_ID = 2;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }

     public static Map<String, String> getGraphVendorQry() {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
            SELECT COUNT(LEAD_ID) FROM LMS.LEADS l WHERE l.LEAD_AVENUE_ID = 8;
            """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }


}
