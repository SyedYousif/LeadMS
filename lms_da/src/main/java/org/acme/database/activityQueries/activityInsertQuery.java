package org.acme.database.activityQueries;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.*;

public class activityInsertQuery {

    public static Map<String, String> insertActivityData(insertActivityRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
            "INSERT INTO LMS.LEAD_ACTIVITIES "+
            "(LEAD_ID, ACTIVITY_DATETIME, ACTIVITY_TYPE_ID, "+ 
            "ACTION_RESULT, NEW_STATUS_ID, CLOSE_REMARK_ID, "+ 
            "REASONING, COMMENT_TEXT, CONVERTED_ACCOUNT_NO, NEXT_ACTION_ID, "+
            "NEXT_FOLLOWUP_AT, CREATED_BY, CONVERTED_ACCOUNT_TITLE) "+
            "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Activity insertion failed");

        return queryMapObj;
    }

    
}
