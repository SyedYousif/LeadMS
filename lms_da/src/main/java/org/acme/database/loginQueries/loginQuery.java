package org.acme.database.loginQueries;
import org.acme.dtos.*;

import java.util.HashMap;
import java.util.Map;

import jakarta.enterprise.context.RequestScoped;
@RequestScoped
public class loginQuery {
    public static Map<String, String> getLoginDetailQry(loginRequestDTO loginRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
         String query = """
        SELECT
        u.USER_ID,
        u.BRANCH_ID,
        b.BRANCH_CODE,
        u.NAME,
        r.ROLE_NAME
        FROM LMS.USERS u
        JOIN LMS.ROLES r
        ON u.ROLE_ID = r.ROLE_ID
        JOIN LMS.BRANCHES b
        ON u.BRANCH_ID = b.BRANCH_ID
        WHERE
        u.USER_ID = ?
        AND u.BRANCH_ID = ?
        AND u.PASSWORD = ?
        AND r.ROLE_NAME = ?
    """;
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }
}
