package com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.hremittransactiontlqueries;

/**
 * Following libraries and classes are imported in the class:
 *
 * dto.TransactionDetailRequestDto       contains all the resquest parameters to perform the TransactionDetails endpoint.
 * dto.TransactionDetailsUpdateRequestDto   contains all the resquest parameters to perform the TransactionDetails endpoint.
 * org.jboss.logging.Logger:             It is used to generate the logs for testing or debugging purpose.
 * enterprise.context.RequestScoped:     Defines the scope of the class.
 * java.util.HashMap                     Hash Map object is created for getting the key value pair of query.
 * java.util.Map                         Map interface is used to create the objet of HashMap for storing the key value pair strings.
 */

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.TransactionDetailRequestDto;
import org.jboss.logging.Logger;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import java.util.HashMap;
import java.util.Map;

/**
 * The name of the class is same as that of Table name in the database
 * and each method in this class contains a specific query w.r.t variants of Transaction Details  microservice.
 * Class Names: HremitTransactionTlQuery.java
 * @version 1.0
 * @return Query String and Error Message
 * @brief  Contains all queries of table TL_SRV_RTPS_TRANSACTIONS related to Transaction Details  dataaccess microservice
 */
@RequestScoped

public class HremitTransactionTlQuery {

    @Inject
    Logger loggerObj;

    /**
     * Map is created and key value is store in this Map.
     * Map consists of Query of TL_SRV_RTPS_TRANSACTIONS table and the Error message.
     * Query Store for getting  Transaction Details Data by AgentId and ReferenceNo.
     * @param transactionDetailRequestDto
     * @return Map of Query and its error.
     */

    public Map<String,String> getTransactionDetailQry(TransactionDetailRequestDto transactionDetailRequestDto){
        Map<String,String> queryMapObj=new HashMap<>();
        String query = "SELECT AgentId,ReferenceNo,ResponseCode,StatusCode,TransactionId,ExchangeCode,StatusUpdateRemark FROM HREMIT_TRANSACTION_Tl WHERE AgentId = "+transactionDetailRequestDto.getAgentId()+" and ReferenceNo = '"+transactionDetailRequestDto.getReferenceNo()+"'";
        loggerObj.info("QUERY _____ "+query);
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 201: No Data Found Against AgentId = "+transactionDetailRequestDto.getAgentId()+" and ReferenceNo = '"+transactionDetailRequestDto.getReferenceNo()+"'");
        return queryMapObj;
    }

}
