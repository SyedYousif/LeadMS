
package org.acme.database.activityQueries;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.searchActivityRequestDTO;

public class activitySearchQuery {

    public static Map<String, String> getActivitySearchQry(
            searchActivityRequestDTO request) {

        Map<String, String> queryMapObj = new HashMap<>();

        StringBuilder query = new StringBuilder(

            "SELECT " +
            "l.LEAD_ID, " +
            "l.CREATED_AT, " +
            "avenue.LOV_VALUE AS LEAD_AVENUE, " +
            "l.CUSTOMER_NAME, " +
            "assign.LOV_VALUE AS ASSIGN_STATUS, " +
            "a.ACCOUNT_TITLE, " +
            "a.ACCOUNT_NUMBER, " +
            "cvr.VISIT_DATETIME, " +
            "l.CURRENT_CITY, " +
            "l.EMAIL, " +
            "l.CURRENT_ADDRESS, " +
            "l.CONTACT_NO, " +

            // Customer visit information
            "business.LOV_VALUE AS BUSINESS_TYPE, " +
            "cvr.INDUSTRY_SECTOR, " +
            "category.LOV_VALUE AS CUSTOMER_CATEGORY, " +
            "purpose.LOV_VALUE AS VISIT_PURPOSE, " +
            "visiting.LOV_VALUE AS PERSONS_VISITING, " +
            "customerType.LOV_VALUE AS CUSTOMER_TYPE, " +
            "cvr.BANKING_WITH, " +
            "cvr.OTHER_BANKS_FACILITIES, " +
            "cvr.KEY_PERSONS_MET, " +
            "cvr.VISIT_SUMMARY, " +
            "cvr.REFERRAL_NAME, " +
            "cvr.REFERRAL_NUMBER, " +

            "classification.LOV_VALUE AS CUSTOMER_CLASSIFICATION, " +
            "cvr.NEXT_VISIT_DEPT, " +
            "cvr.NEXT_VISIT_OFFICIALS, " +
            "cvr.PREMISES_ADDRESS, " +
            "cvr.KEY_SUPPLIER, " +
            "cvr.KEY_BUYER, " +

            // Latest follow-up date/time
            "(SELECT la.NEXT_FOLLOWUP_AT " +
            " FROM LMS.LEAD_ACTIVITIES la " +
            " WHERE la.LEAD_ID = l.LEAD_ID " +
            " ORDER BY la.ACTIVITY_DATETIME DESC " +
            " FETCH FIRST 1 ROW ONLY) AS NEXT_FOLLOWUP_AT, " +

            // Branch and remarks
            "b.BRANCH_NAME, " +
            "l.REMARKS " +

            "FROM LMS.LEADS l " +

            "LEFT JOIN LMS.ACCOUNTS a " +
            "ON l.ACCOUNT_ID = a.ID " +

            "JOIN LMS.CUSTOMER_VISIT_REPORTS cvr " +
            "ON l.LEAD_ID = cvr.LEAD_ID " +

            "JOIN LMS.LOV_MASTER avenue " +
            "ON l.LEAD_AVENUE_ID = avenue.LOV_ID " +

            "JOIN LMS.LOV_MASTER assign " +
            "ON l.ASSIGN_STATUS_ID = assign.LOV_ID " +

            "JOIN LMS.LOV_MASTER business " +
            "ON cvr.BUSINESS_TYPE_ID = business.LOV_ID " +

            "JOIN LMS.LOV_MASTER category " +
            "ON cvr.CUSTOMER_CATEGORY_ID = category.LOV_ID " +

            "JOIN LMS.LOV_MASTER purpose " +
            "ON cvr.VISIT_PURPOSE_ID = purpose.LOV_ID " +

            "JOIN LMS.LOV_MASTER visiting " +
            "ON cvr.PERSONS_VISITING_ID = visiting.LOV_ID " +

            // Customer type lookup
            "LEFT JOIN LMS.LOV_MASTER customerType " +
            "ON cvr.CUSTOMER_TYPE_ID = customerType.LOV_ID " +

            "JOIN LMS.LOV_MASTER classification " +
            "ON cvr.CLASSIFICATION_ID = classification.LOV_ID " +

            "JOIN LMS.BRANCHES b " +
            "ON l.BRANCH_ID = b.BRANCH_ID " +

            "WHERE l.BRANCH_ID = ? "
        );

        // Lead avenue filter
        if (request.getLEAD_AVENUE_ID() != null) {
            query.append(" AND l.LEAD_AVENUE_ID = ? ");
        }

        // Assignment status filter
        if (request.getASSIGN_STATUS_ID() != null) {
            query.append(" AND l.ASSIGN_STATUS_ID = ? ");
        }

        // Customer name filter
        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {

            query.append(
                " AND UPPER(l.CUSTOMER_NAME) LIKE UPPER(?) "
            );
        }

        query.append(" ORDER BY l.LEAD_ID DESC ");

        queryMapObj.put("queryString", query.toString());

        return queryMapObj;
    }
}
