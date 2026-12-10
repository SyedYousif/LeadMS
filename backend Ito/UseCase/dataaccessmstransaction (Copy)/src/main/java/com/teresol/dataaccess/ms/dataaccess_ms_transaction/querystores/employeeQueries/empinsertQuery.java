package com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.empdetpostreqDTO;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.empdetreqDTO;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Utility;
/**
 * Following libraries and classes are imported in the class:
 *
 * dto.TransactionDetailRequestDto       contains all the request parameters to perform the TransactionDetails,insertRtpsActivityLogDetail endpoint.
 * enterprise.context.RequestScoped:     Defines the scope of the class.
 * java.util.HashMap                     Hash Map object is created for getting the key value pair of query.
 * java.util.Map                         Map interface is used to create the objet of HashMap for storing the key value pair strings.
 */
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import java.util.HashMap;
import java.util.Map;
import org.jboss.logging.Logger;


/**
 * The name of the class is same as that of Table name in the database
 * and each method in this class contains a specific query w.r.t variants of Transaction Details  microservice.
 * Class Names: HremitRtpsActivityLogTlInsertQuery.java
 * @version 1.0
 * @return Query String and Error Message
 * @brief  Contains all queries of table TL_SRV_RTPS_ACTIVITY_LOG related to Transaction Details  dataaccess microservice
 */
@RequestScoped
public class empinsertQuery {

    @Inject
    static
    Utility utilityObj;

    @Inject
    // static
    Logger loggerObj;
    /**
     * Map is created and key value is store in this Map.
     * Map consists of Query of TL_SRV_RTPS_ACTIVITY_LOG table and the Error message.
     * Query Store for inserting  Transaction Details Data.
     * @param empdetpostreqDTO
     * @return Map of Query and its error.
     */
    public static Map<String,String> insertEmployeeData(empdetpostreqDTO empdetpostreqDto){

        Map<String,String> queryMapObj=new HashMap<>();
        // loggerObj.info("Employee data: " + empdetpostreqDto);

        String query = "INSERT INTO DB2ADMIN.EMPLOYEE_TL (EMPLOYEE_ID,EMPLOYEE_NAME,CONTACT_NO,EMAIL,ADDRESS) " +
                "VALUES ("+empdetpostreqDto.getEmployee_id()+", '"+empdetpostreqDto.getEmployee_name()+"', '"+empdetpostreqDto.getContact_no()+"', '"+empdetpostreqDto.getEmail()+"', '"+empdetpostreqDTO.getAddress()+"')" + ";";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: Insertion is not executed");
        return queryMapObj;
    }



}
