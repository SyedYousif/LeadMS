
package org.acme.database.customerInfoQueries;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.customerInfoRequestDTO;

public class customerInfoQuery {

    public static Map<String, String> getBranchIdByCodeQry(
            customerInfoRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
            "SELECT BRANCH_ID " +
            "FROM LMS.BRANCHES " +
            "WHERE BRANCH_CODE = ?";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Branch not found");

        return queryMapObj;
    }

    public static Map<String, String> insertLeadData(
            customerInfoRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
    "INSERT INTO LMS.LEADS " +
    "(LEAD_AVENUE_ID, BRANCH_ID, CUSTOMER_NAME, CONTACT_NO, " +
    "EMAIL, CURRENT_ADDRESS, CURRENT_CITY, CNIC, ACCOUNT_NUMBER, " +
    "ACCOUNT_TITLE, STATUS_ID, ASSIGN_STATUS_ID, IS_SUBMITTED, " +
    "CREATED_BY, REMARKS, CREATED_AT) " +
    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ? , ? , CURRENT TIMESTAMP)";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Lead insertion failed");

        return queryMapObj;
    }

    public static Map<String, String> insertCustomerData(
            customerInfoRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        String query =
            "INSERT INTO LMS.CUSTOMER_VISIT_REPORTS " +
            "(LEAD_ID, VISIT_DATETIME, CUSTOMER_TYPE_ID, BUSINESS_TYPE_ID, " +
            "CUSTOMER_CATEGORY_ID, VISIT_PURPOSE_ID, PERSONS_VISITING_ID, " +
            "CLASSIFICATION_ID, INDUSTRY_SECTOR, KEY_PERSONS_MET, BANKING_WITH, " +
            "OTHER_BANKS_FACILITIES, PREMISES_ADDRESS, NEXT_VISIT_DEPT, " +
            "NEXT_VISIT_OFFICIALS, KEY_SUPPLIER, KEY_BUYER, VISIT_SUMMARY, " +
            "REFERRAL_NAME, REFERRAL_NUMBER) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        queryMapObj.put("queryString", query);
        queryMapObj.put("errorMessage", "Customer visit report insertion failed");

        return queryMapObj;
    }

    public static Map<String, String> updateLeadData(
        customerInfoRequestDTO request) {

    Map<String, String> queryMapObj = new HashMap<>();

    String query =
        "UPDATE LMS.LEADS SET " +
        "LEAD_AVENUE_ID = ?, " +
        "CUSTOMER_NAME = ?, " +
        "CONTACT_NO = ?, " +
        "EMAIL = ?, " +
        "CURRENT_ADDRESS = ?, " +
        "CURRENT_CITY = ?, " +
        "CNIC = ?, " +
        "ACCOUNT_NUMBER = ?, " +
        "ACCOUNT_TITLE = ?, " +
        "STATUS_ID = 3, " +
        "ASSIGN_STATUS_ID = ?, " +
        "IS_SUBMITTED = ?, " +
        "REMARKS = ? " +
        "WHERE LEAD_ID = ? AND BRANCH_ID = ?";

    queryMapObj.put("queryString", query);
    queryMapObj.put("errorMessage", "Lead update failed");

    return queryMapObj;
}

public static Map<String, String> updateCustomerData(
        customerInfoRequestDTO request) {

    Map<String, String> queryMapObj = new HashMap<>();

    String query =
        "UPDATE LMS.CUSTOMER_VISIT_REPORTS SET " +
        "VISIT_DATETIME = ?, " +
        "CUSTOMER_TYPE_ID = ?, " +
        "BUSINESS_TYPE_ID = ?, " +
        "CUSTOMER_CATEGORY_ID = ?, " +
        "VISIT_PURPOSE_ID = ?, " +
        "PERSONS_VISITING_ID = ?, " +
        "CLASSIFICATION_ID = ?, " +
        "INDUSTRY_SECTOR = ?, " +
        "KEY_PERSONS_MET = ?, " +
        "BANKING_WITH = ?, " +
        "OTHER_BANKS_FACILITIES = ?, " +
        "PREMISES_ADDRESS = ?, " +
        "NEXT_VISIT_DEPT = ?, " +
        "NEXT_VISIT_OFFICIALS = ?, " +
        "KEY_SUPPLIER = ?, " +
        "KEY_BUYER = ?, " +
        "VISIT_SUMMARY = ?, " +
        "REFERRAL_NAME = ?, " +
        "REFERRAL_NUMBER = ? " +
        "WHERE LEAD_ID = ?";

    queryMapObj.put("queryString", query);
    queryMapObj.put(
        "errorMessage",
        "Customer visit report update failed"
    );

    return queryMapObj;
}
}
