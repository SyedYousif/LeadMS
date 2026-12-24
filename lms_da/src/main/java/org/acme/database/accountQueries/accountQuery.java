
package org.acme.database.accountQueries;

import java.util.HashMap;
import java.util.Map;

public class accountQuery {
    public static Map<String, String> getAccountByNumberQry() {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
                "SELECT ID, ACCOUNT_NUMBER, ACCOUNT_TITLE " +
                "FROM LMS.ACCOUNTS " +
                "WHERE ACCOUNT_NUMBER = ?";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Account not found");

        return queryMapObj;
    }

    public static Map<String, String> insertAccountQry() {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
                "INSERT INTO LMS.ACCOUNTS " +
                "(ACCOUNT_NUMBER, ACCOUNT_TITLE) " +
                "VALUES (?, ?)";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Account insertion failed");

        return queryMapObj;
    }

}
