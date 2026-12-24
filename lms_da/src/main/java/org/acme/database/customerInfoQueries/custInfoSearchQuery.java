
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
            "l.LEAD_ID, cvr.REPORT_ID, " +
            "avenue.LOV_VALUE AS LEAD_AVENUE, " +
            "b.BRANCH_CODE, " +
            "l.CUSTOMER_NAME, l.CONTACT_NO, " +
            "l.EMAIL, l.CURRENT_ADDRESS, l.CURRENT_CITY, " +
            "l.REMARKS, " +
            "cvr.VISIT_DATETIME, " +
            "business.LOV_VALUE AS BUSINESS_TYPE, " +
            "category.LOV_VALUE AS CUSTOMER_CATEGORY, " +
            "purpose.LOV_VALUE AS VISIT_PURPOSE, " +
            "visiting.LOV_VALUE AS PERSONS_VISITING, " +
            "customerType.LOV_VALUE AS CUSTOMER_TYPE, " +
            "cvr.BANKING_WITH, cvr.KEY_PERSONS_MET, " +
            "a.ACCOUNT_NUMBER, cvr.OTHER_BANKS_FACILITIES, " +
            "cvr.PREMISES_ADDRESS, cvr.INDUSTRY_SECTOR, " +
            "classification.LOV_VALUE AS CLASSIFICATION, " +
            "cvr.NEXT_VISIT_DEPT, cvr.NEXT_VISIT_OFFICIALS, " +
            "cvr.KEY_SUPPLIER, cvr.KEY_BUYER, " +
            "cvr.REFERRAL_NAME, cvr.REFERRAL_NUMBER, " +
            "cvr.VISIT_SUMMARY, " +
            "status.NAME AS STATUS, " +
            "assign.LOV_VALUE AS ASSIGN_STATUS, " +
            "l.CNIC, a.ACCOUNT_TITLE, l.CREATED_BY " +

            "FROM LMS.LEADS l " +

            "LEFT JOIN LMS.ACCOUNTS a " +
            "ON l.ACCOUNT_ID = a.ID " +

            "INNER JOIN LMS.CUSTOMER_VISIT_REPORTS cvr " +
            "ON l.LEAD_ID = cvr.LEAD_ID " +

            "INNER JOIN LMS.BRANCHES b " +
            "ON l.BRANCH_ID = b.BRANCH_ID " +

            "LEFT JOIN LMS.LOV_MASTER avenue " +
            "ON l.LEAD_AVENUE_ID = avenue.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER assign " +
            "ON l.ASSIGN_STATUS_ID = assign.LOV_ID " +

            "LEFT JOIN LMS.LEAD_STATUS status " +
            "ON l.STATUS_ID = status.STATUS_ID " +

            "LEFT JOIN LMS.LOV_MASTER business " +
            "ON cvr.BUSINESS_TYPE_ID = business.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER category " +
            "ON cvr.CUSTOMER_CATEGORY_ID = category.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER purpose " +
            "ON cvr.VISIT_PURPOSE_ID = purpose.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER visiting " +
            "ON cvr.PERSONS_VISITING_ID = visiting.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER customerType " +
            "ON cvr.CUSTOMER_TYPE_ID = customerType.LOV_ID " +

            "LEFT JOIN LMS.LOV_MASTER classification " +
            "ON cvr.CLASSIFICATION_ID = classification.LOV_ID " +

            "WHERE b.BRANCH_CODE = ? "
        );

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {
            query.append(
                " AND UPPER(l.CUSTOMER_NAME) LIKE UPPER(?) "
            );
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
