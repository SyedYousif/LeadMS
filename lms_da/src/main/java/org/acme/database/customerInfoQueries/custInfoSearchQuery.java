
package org.acme.database.customerInfoQueries;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.custInfoSearchRequestDTO;

public class custInfoSearchQuery {

    public static Map<String, String> getCustInfoSearchQry(
            custInfoSearchRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        StringBuilder query = new StringBuilder(
            "SELECT " +
            "l.LEAD_ID, cvr.REPORT_ID, l.LEAD_AVENUE_ID, " +
            "b.BRANCH_CODE, l.CUSTOMER_NAME, l.CONTACT_NO, " +
            "l.EMAIL, l.CURRENT_ADDRESS, l.CURRENT_CITY, " +
            "cvr.VISIT_DATETIME, cvr.BUSINESS_TYPE_ID, " +
            "cvr.CUSTOMER_CATEGORY_ID, cvr.VISIT_PURPOSE_ID, " +
            "cvr.PERSONS_VISITING_ID, cvr.CUSTOMER_TYPE_ID, " +
            "cvr.BANKING_WITH, cvr.KEY_PERSONS_MET, " +
            "l.ACCOUNT_NUMBER, cvr.OTHER_BANKS_FACILITIES, " +
            "cvr.PREMISES_ADDRESS, cvr.INDUSTRY_SECTOR, " +
            "cvr.CLASSIFICATION_ID, cvr.NEXT_VISIT_DEPT, " +
            "cvr.NEXT_VISIT_OFFICIALS, cvr.KEY_SUPPLIER, " +
            "cvr.KEY_BUYER, cvr.REFERRAL_NAME, " +
            "cvr.REFERRAL_NUMBER, cvr.VISIT_SUMMARY, " +
            "l.STATUS_ID, l.ASSIGN_STATUS_ID, " +
            "l.CNIC, l.ACCOUNT_TITLE, l.CREATED_BY " +
            "FROM LMS.LEADS l " +
            "INNER JOIN LMS.CUSTOMER_VISIT_REPORTS cvr " +
            "ON l.LEAD_ID = cvr.LEAD_ID " +
            "INNER JOIN LMS.BRANCHES b " +
            "ON l.BRANCH_ID = b.BRANCH_ID " +
            "WHERE b.BRANCH_CODE = ? "
        );

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {
            query.append(" AND UPPER(l.CUSTOMER_NAME) LIKE UPPER(?) ");
        }

        if (request.getLEAD_ID() != null) {
            query.append(" AND l.LEAD_ID = ? ");
        }

        if (request.getCNIC() != null
                && !request.getCNIC().trim().isEmpty()) {
            query.append(" AND l.CNIC = ? ");
        }

        if (request.getSTATUS_ID() != null) {
            query.append(" AND l.STATUS_ID = ? ");
        }

        if (request.getCONTACT_NO() != null
                && !request.getCONTACT_NO().trim().isEmpty()) {
            query.append(" AND l.CONTACT_NO = ? ");
        }

        query.append(" ORDER BY l.LEAD_ID DESC ");

        queryMapObj.put("queryString", query.toString());

        return queryMapObj;
    }
}
