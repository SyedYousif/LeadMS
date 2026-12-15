package org.acme.database.customerInfoQueries;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

import java.util.HashMap;
import java.util.Map;

import org.acme.dtos.customerInfoRequestDTO;
import org.acme.util.Utility;
import org.jboss.logging.Logger;

@RequestScoped
public class customerInfoQuery {

    public static Map<String,String> insertCustomerData(customerInfoRequestDTO customerInfoRequestDTO){

        Map<String,String> queryMapObj=new HashMap<>();
        String query = "INSERT INTO LMS.CUSTOMER_VISIT_REPORTS " + 
        "(LEAD_ID, VISIT_DATETIME, CUSTOMER_TYPE_ID, BUSINESS_TYPE_ID, CUSTOMER_CATEGORY_ID, VISIT_PURPOSE_ID," + 
        "PERSONS_VISITING_ID, CLASSIFICATION_ID, INDUSTRY_SECTOR, KEY_PERSONS_MET, BANKING_WITH, OTHER_BANKS_FACILITIES, " +
        "PREMISES_ADDRESS, NEXT_VISIT_DEPT, NEXT_VISIT_OFFICIALS, KEY_SUPPLIER, KEY_BUYER, VISIT_SUMMARY, " +
        "REFERRAL_NAME, REFERRAL_NUMBER) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: Insertion is not executed");
        return queryMapObj;
    }



}
