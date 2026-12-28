
package org.acme.database.viewReportQueries;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.*;

public class viewReportQuery{

    public static Map<String, String> getviewReportQry(viewReportRequestDTO request) {Map<String, String> queryMapObj = new HashMap<>();

        
StringBuilder query = new StringBuilder(
    "SELECT " +
"l.LEAD_ID, " +
"l.CREATED_AT, " +
"creator.NAME AS CREATED_BY_NAME, " +
"b.BRANCH_CODE AS INITIATOR_BRANCH_CODE, " +
"b.BRANCH_CODE AS ASSIGN_BRANCH_CODE, " +
"b.BRANCH_NAME AS ASSIGN_ZONE, " +
"avenue.LOV_VALUE AS LEAD_AVENUE, " +
"status.NAME AS STATUS, " +
"l.CUSTOMER_NAME, " +
"assign.LOV_VALUE AS ASSIGN_STATUS, " +
    "a.ACCOUNT_TITLE, " +
    "a.ACCOUNT_NUMBER, " +
    "(SELECT la.CONVERTED_ACCOUNT_NO " +
" FROM LMS.LEAD_ACTIVITIES la " +
" WHERE la.LEAD_ID = l.LEAD_ID " +
" AND la.CONVERTED_ACCOUNT_NO IS NOT NULL " +
" ORDER BY la.ACTIVITY_DATETIME DESC " +
" FETCH FIRST 1 ROW ONLY) AS CONVERTED_ACCOUNT_NUMBER, " +
    "cvr.VISIT_DATETIME, " +
    "l.CURRENT_CITY, " +
    "l.EMAIL, " +
    "l.CURRENT_ADDRESS, " +
    "l.CONTACT_NO, " +
    "business.LOV_VALUE AS BUSINESS_TYPE, " +
    "cvr.INDUSTRY_SECTOR, " +
    "category.LOV_VALUE AS CUSTOMER_CATEGORY, " +
    "purpose.LOV_VALUE AS VISIT_PURPOSE, " +
    "visiting.LOV_VALUE AS PERSONS_VISITING, " +
    "cvr.BANKING_WITH, " +
    "cvr.OTHER_BANKS_FACILITIES, " +
    "classification.LOV_VALUE AS CUSTOMER_CLASSIFICATION, " +
    "cvr.NEXT_VISIT_DEPT, " +
    "cvr.NEXT_VISIT_OFFICIALS, " +
    "cvr.PREMISES_ADDRESS, " +
    "cvr.KEY_SUPPLIER, " +
    "cvr.KEY_BUYER, " +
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

    "LEFT JOIN LMS.LEAD_STATUS status " +
"ON l.STATUS_ID = status.STATUS_ID " +

"LEFT JOIN LMS.USERS creator " +
"ON l.CREATED_BY = creator.USER_ID " +

    "JOIN LMS.LOV_MASTER business " +
    "ON cvr.BUSINESS_TYPE_ID = business.LOV_ID " +

    "JOIN LMS.LOV_MASTER category " +
    "ON cvr.CUSTOMER_CATEGORY_ID = category.LOV_ID " +

    "JOIN LMS.LOV_MASTER purpose " +
    "ON cvr.VISIT_PURPOSE_ID = purpose.LOV_ID " +

    "JOIN LMS.LOV_MASTER visiting " +
    "ON cvr.PERSONS_VISITING_ID = visiting.LOV_ID " +

    "JOIN LMS.LOV_MASTER classification " +
    "ON cvr.CLASSIFICATION_ID = classification.LOV_ID " +

    "JOIN LMS.BRANCHES b " +
    "ON l.BRANCH_ID = b.BRANCH_ID " +

    "WHERE 1 = 1 "
);

        if (request.getLEAD_AVENUE_ID() != null) {
            query.append(" AND l.LEAD_AVENUE_ID = ? ");
        }
        

        if (request.getSTATUS_ID() != null) {
            query.append(" AND l.STATUS_ID = ? ");
        }

        if (request.getIS_SUBMITTED() != null) {
            query.append(" AND l.IS_SUBMITTED = ? ");
        }

        if (request.getCUSTOMER_NAME() != null
                && !request.getCUSTOMER_NAME().trim().isEmpty()) {
            query.append(" AND UPPER(l.CUSTOMER_NAME) LIKE UPPER(?) ");
        }

        if (request.getBRANCH_CODE() != null
                && !request.getBRANCH_CODE().trim().isEmpty()) {
            query.append(" AND b.BRANCH_CODE = ? ");
        }

        if (request.getCONTACT_NO() != null
                && !request.getCONTACT_NO().trim().isEmpty()) {
            query.append(" AND l.CONTACT_NO = ? ");
        }

        if (request.getCNIC() != null
                && !request.getCNIC().trim().isEmpty()) {
            query.append(" AND l.CNIC = ? ");
        }

        if (request.getLEAD_ID() != null) {
            query.append(" AND l.LEAD_ID = ? ");
        }

        if (request.getDateFrom() != null) {
        query.append(" AND l.CREATED_AT >= ? ");
        }

        if (request.getDateTo() != null) {
        query.append(" AND l.CREATED_AT < ? ");
        }

        query.append(" ORDER BY l.LEAD_ID DESC ");

        queryMapObj.put("queryString", query.toString());

        return queryMapObj;
    }
}
