package com.teresol.dataaccess.ms.dataaccess_ms_transaction.services;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.*;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.dbQueries.DbQueries;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.empQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.empinsertQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.employeeQueries;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.hremitrtpstitlefetchtlqueries.HremitRtpsTitleFetchTlUpdateQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.hremitrtpsactivityLogtlqueries.HremitRtpsActivityLogTlInsertQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.hremittransactiontlqueries.HremitTransactionTlQuery;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ConstantValues;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Utility;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.connection.Datasources;
import org.jboss.logging.Logger;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidParameterException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * MainTransactionService class where all the methods of Transaction Details Endpoint are written.
 * In this class if else conditions are created and query strings are created on the basis of these conditions and then query is executed and then result is fetched.
 * Service Names:    MainTransactionService.java
 * Calling Classes:  Datasources, Logger, Utility, HremitTransactionTlQuery, TlMstRtpsStatusCodesQuery,HremitTransactionUpdateQuery
 *
 * @version 1.0
 * @brief Contains All logic, Database connectivity, generate query, execute query and return ResultSet, response  as DTO
 */

@RequestScoped

public class MainTransactionService {

    /**
     * HremitTransactionTlQuery  class is used to getter query string of TL_SRV_RTPS_TRANSACTIONS.
     */
    @Inject
    HremitTransactionTlQuery hremitTransactionTlQuery;

    /**
     * HremitRtpsActivityLogTlInsertQuery  class is used to getter query string of TL_SRV_RTPS_COUNTRY joined with TL_SRV_RTPS_DOC_TYPE and TL_SRV_RTPS_CITY and TL_MST_RTPS_BANKS, TL_SRV_RTPS_CURRENCY, TL_MST_TieUp, TL_SRV_RTPS_TITLE_FETCH, .
     */
    @Inject
    HremitRtpsActivityLogTlInsertQuery hremitRtpsActivityLogTlInsertQuery;


    /**
     * HremitRtpsTitleFetchTlUpdateQuery  class is used to getter query string of HREMIT_RTPS_TITLE_FETCH_TL.
     */
    @Inject
    HremitRtpsTitleFetchTlUpdateQuery hremitRtpsTitleFetchTlUpdateQuery;

    @Inject
    DbQueries dbQueries;

    /**
     * Datasources is custom class which used to call the method get connection of sql server.
     */
    @Inject
    Datasources datasources;

    /**
     * Logger class is imported to generate the logs for testing and showing records on console.
     */
    @Inject
    Logger loggerObj;

    /**
     * Utility method is used to call the util methods used by the  service.
     */
    @Inject
    Utility utilityObj;

    @Inject
    ConstantValues constantValues;

    public List<TransactionDetailResponseDto> getRefNoTransactionDetail(TransactionDetailRequestDto transactionDetailRequestDto)
            throws Exception {

        loggerObj.info("Request of transactionDetailRequestDto on getRefNoTransactionDetail service method");

        Map<String, String> queryMapObj = null;
        TransactionDetailResponseDto responsedto = new TransactionDetailResponseDto();
        List<TransactionDetailResponseDto> responsedtoList = new ArrayList<>();

        if (transactionDetailRequestDto.getAgentId() != null && 
                !utilityObj.nullToEmptyStr(transactionDetailRequestDto.getReferenceNo()).equals("") &&
                transactionDetailRequestDto.getSourceId() == null &&
                (utilityObj.nullToEmptyStr(transactionDetailRequestDto.getExchangeCode()).equals("") || transactionDetailRequestDto.getExchangeCode().equals(null))) {
            loggerObj.info("Request on getRefNoTransactionDetail with Agent ID and Reference No");
            queryMapObj = hremitTransactionTlQuery.getTransactionDetailQry(transactionDetailRequestDto);
        } else {
            loggerObj.info("Invalid Parameters Inside Data Access getRefNoTransactionDetail");

            responsedto.setErrorMessage("TieUp 204: Invalid Parameters");
            responsedto.setMboolean(true);
            responsedtoList.clear();
            responsedtoList.add((responsedto));
            return responsedtoList;
        }

        loggerObj.info(queryMapObj.get("queryString"));
        responsedtoList = fnExecuteQuery(transactionDetailRequestDto.getBranchCode(), queryMapObj.get("queryString"), TransactionDetailResponseDto.class);

        if (!responsedtoList.isEmpty()) {

            if (transactionDetailRequestDto.getAgentId() != null && !utilityObj.nullToEmptyStr(transactionDetailRequestDto.getReferenceNo()).equals("") && (utilityObj.nullToEmptyStr(transactionDetailRequestDto.getExchangeCode()).equals("") || transactionDetailRequestDto.getExchangeCode().equals(null))) {
                loggerObj.info("if");
                responsedto.setAgentId(responsedtoList.get(0).getAgentId());
                responsedto.setReferenceNo(responsedtoList.get(0).getReferenceNo());
                responsedto.setResponseCode(responsedtoList.get(0).getResponseCode());
                responsedto.setStatusCode(responsedtoList.get(0).getStatusCode());
                responsedto.setTransactionId(responsedtoList.get(0).getTransactionId());
                responsedto.setExchangeCode(responsedtoList.get(0).getExchangeCode());
                responsedto.setStatusCode(responsedtoList.get(0).getStatusCode());
                responsedto.setStatusUpdateRemark(responsedtoList.get(0).getStatusUpdateRemark());
                responsedtoList.clear();
                responsedtoList.add((responsedto));
                loggerObj.info("Query executed successfully, " + responsedtoList);
            } else {
                loggerObj.info("else");
                responsedto.setMboolean(false);
                responsedtoList.clear();
                responsedtoList.add((responsedto));
                loggerObj.info("Query executed successfully, " + responsedtoList);

            }
        } else {
            loggerObj.info("Query executed successfully but returns empty list");

            responsedto.setErrorMessage(queryMapObj.get("errorMessage"));
            responsedto.setMboolean(true);
            responsedtoList.clear();
            responsedtoList.add((responsedto));
        }
        return responsedtoList;
    }

    /**
     * insertRtpsActivityLogDetail is the method in which query strings are created on the basis of response and optional parameters and then Query is executed by calling the fnExecuteUpdate method.
     *
     * @param transactionDetailPostRequestDto
     * @return List of TransactionDetailPostResponseDto Response (statusMessage and mboolean).
     */
    public List<TransactionDetailPostResponseDto> insertRtpsActivityLogDetail(TransactionDetailPostRequestDto transactionDetailPostRequestDto) throws Exception, InvocationTargetException, IllegalAccessException, NoSuchMethodException {

        loggerObj.info("Request of transactionDetailPostRequestDto on insertRtpsActivityLogDetail service method");

        Map<String, String> queryMapObj = null;
        TransactionDetailPostResponseDto responsedto = new TransactionDetailPostResponseDto();
        List<TransactionDetailPostResponseDto> responsedtoList = new ArrayList<>();

        queryMapObj = hremitRtpsActivityLogTlInsertQuery.insertRtpsActivityLog(transactionDetailPostRequestDto);
        loggerObj.info(queryMapObj.get("queryString"));
        int rows_affect = fnExecuteUpdate(queryMapObj.get("queryString"), transactionDetailPostRequestDto.getBranchCode());
        loggerObj.info("execution result: " + rows_affect);

        if (rows_affect > 0) {
            loggerObj.info("Query executed successfully, Data inserted into DB");

            responsedto.setMboolean(false);
            responsedto.setMessage(constantValues.projectName + constantValues.successMessageCode + " : " + constantValues.successfullyInsertedMessageDesc);
            responsedtoList.clear();
            responsedtoList.add((responsedto));
        } else {
            loggerObj.info("Data not Inserted, return with mBoolean : true and error message");
            responsedto.setMboolean(true);
            responsedto.setMessage(queryMapObj.get("errorMessage"));
            responsedtoList.clear();
            responsedtoList.add((responsedto));
        }
        return responsedtoList;
    }

    /**
     * insertRtpsActivityLogDetail is the method in which query strings are created on the basis of response and optional parameters and then Query is executed by calling the fnExecuteUpdate method.
     *
     * @param empdetpostreqDTO
     * @return List of TransactionDetailPostResponseDto Response (statusMessage and mboolean).
     */
    public List<empdetpostresDTO> insertEmployeeData(empdetpostreqDTO empdetpostreqDto) throws Exception, InvocationTargetException, IllegalAccessException, NoSuchMethodException {

        loggerObj.info("Request of employeeDetailPostRequestDto on insertEmployeeData service method");

        Map<String, String> queryMapObj = null;
        empdetpostresDTO responsedto = new empdetpostresDTO();
        List<empdetpostresDTO> responsedtoList = new ArrayList<>();

        queryMapObj = empinsertQuery.insertEmployeeData(empdetpostreqDto);
        loggerObj.info("Employee Query: " + queryMapObj);
        loggerObj.info(queryMapObj.get("queryString"));
        int rows_affect = fnExecuteUpdate(queryMapObj.get("queryString"));
        loggerObj.info("execution result: " + rows_affect);

        if (rows_affect > 0) {
            loggerObj.info("Query executed successfully, Data inserted into DB");

            //responsedto.setMboolean(false);
            //responsedto.setMessage(constantValues.projectName + constantValues.successMessageCode + " : " + constantValues.successfullyInsertedMessageDesc);
            responsedtoList.clear();
            responsedtoList.add((responsedto));
        } else {
            loggerObj.info("Data not Inserted, return with mBoolean : true and error message");
            //responsedto.setMboolean(true);
            //responsedto.setMessage(queryMapObj.get("errorMessage"));
            responsedtoList.clear();
            responsedtoList.add((responsedto));
        }
        return responsedtoList;
    }

    /**
     * fnUpdateTitleFetch is the method in which query strings are created on the basis of response and optional parameters and then Query is executed by calling the fnExecuteUpdate method.
     * @param   hremitRtpsTitleFetchUpdateRequestDto
     * @return  List of PrcDetailSecUpdateResponseDto Response.
     */
    public List<HremitRtpsTitleFetchUpdateResponseDto> fnUpdateTitleFetch(HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto)
            throws Exception {

        Map<String,String> queryMapObj = null;
        HremitRtpsTitleFetchUpdateResponseDto responsedto = new HremitRtpsTitleFetchUpdateResponseDto();

        queryMapObj = hremitRtpsTitleFetchTlUpdateQuery.updateTitleFetchQuery(hremitRtpsTitleFetchUpdateRequestDto);
        List<HremitRtpsTitleFetchUpdateResponseDto> responsedtoList = new ArrayList<>();
        loggerObj.info(queryMapObj.get("queryString"));
        int n = fnExecuteUpdate(queryMapObj.get("queryString") , hremitRtpsTitleFetchUpdateRequestDto.getBranchCode().toString());

        if (n > 0) {
            loggerObj.info("Query executed successfully, Data updated in DB");
            responsedto.setMessage("TIEUP 200: Data Updated Successfully");
            responsedto.setmBoolean(false);
            responsedtoList.add(responsedto);

            return responsedtoList;
        }
        else {
            loggerObj.info("Data not updated, return with mBoolean : true and error message");
            responsedto.setErrorMessage(queryMapObj.get("errorMessage"));
            responsedto.setmBoolean(true);
            responsedtoList.add((responsedto) );
            return responsedtoList;
        }
    }

    public List<CustomerDetailResponseDTO> getCustomerInformation(CustomerDetailRequestDTO customerDetailRequestDTOO) throws Exception {
        loggerObj.info("The 'getCustomerInformation' service method was called.");

        Map<String, String> queryMapObj = null;
        CustomerDetailResponseDTO responseDto = new CustomerDetailResponseDTO();
        List<CustomerDetailResponseDTO> responsedtoList = new ArrayList<>();

        if (customerDetailRequestDTOO.getToDate() != null && customerDetailRequestDTOO.getFromDate() != null) {
            loggerObj.info("Request on getOrderInformation with To Date and From Date");
            queryMapObj = dbQueries.getCustomerOrderDetailsQry(customerDetailRequestDTOO);
        } else {
            loggerObj.info("Invalid Parameters Inside Data Access getRefNoTransactionDetail");

            responseDto.setErrorMessage("TieUp 204: Invalid Parameters");
            responseDto.setmBoolean(true);
            responsedtoList.add((responseDto));
            return responsedtoList;
        }

        loggerObj.info(queryMapObj.get("queryString"));
        responsedtoList = fnExecuteQuery("", queryMapObj.get("queryString"), CustomerDetailResponseDTO.class);

        if (!responsedtoList.isEmpty()) {
            if (customerDetailRequestDTOO.getToDate() != null && customerDetailRequestDTOO.getFromDate() != null) {
                loggerObj.info("if");
                loggerObj.info("Query executed successfully, " + responsedtoList);
            } else {
                loggerObj.info("else");
                responseDto.setmBoolean(false);
                responsedtoList.clear();
                responsedtoList.add((responseDto));
                loggerObj.info("Query executed successfully, " + responsedtoList);
            }
        } else {
            loggerObj.info("Query executed successfully but returns empty list");

            responseDto.setErrorMessage(queryMapObj.get("errorMessage"));
            responseDto.setmBoolean(true);
            responsedtoList.clear();
            responsedtoList.add((responseDto));
        }
        return responsedtoList;
    }

    public List<empdetresDTO> getEmployeeInformation(EmployeeDetailRequestDTO EmployeeDetailRequestDTOO) throws Exception {
        loggerObj.info("The 'getEmployeeInformation' service method was called.");

        Map<String, String> queryMapObj = null;
        empdetresDTO responseDto = new empdetresDTO();
        List<empdetresDTO> responsedtoList = new ArrayList<>();

        //if (EmployeeDetailRequestDTO.getEmployee_id() != null) {
            loggerObj.info("Request on getEmployeeInformation with Employee ID");
            queryMapObj = empQuery.getEmployeeDetailsQry(EmployeeDetailRequestDTOO);
        //} else {
        loggerObj.info(queryMapObj.get("queryString"));
        responsedtoList = fnExecuteQuery("", queryMapObj.get("queryString"), empdetresDTO.class);

        if (!responsedtoList.isEmpty()) {
            //if (EmployeeDetailRequestDTOO.getEmployee_id() != null) {
                loggerObj.info("if");
                loggerObj.info("Query executed successfully, " + responsedtoList);
            //} else {
        } else {
            loggerObj.info("Query executed successfully but returns empty list");
        }
        return responsedtoList;
    }

    public List<OrderDetailsResponseDTO> getOrderInformation(OrderDetailsRequestDTO orderDetailsRequestDTO) throws Exception {
        loggerObj.info("The 'getOrderInformation' service method was called.");

        Map<String, String> queryMapObj = null;
        OrderDetailsResponseDTO responseDto = new OrderDetailsResponseDTO();
        List<OrderDetailsResponseDTO> responsedtoList = new ArrayList<>();

        if (orderDetailsRequestDTO.getToDate() != null && orderDetailsRequestDTO.getFromDate() != null) {
            loggerObj.info("Request on getOrderInformation with To Date and From Date");
            queryMapObj = dbQueries.getOrderDetailsQry(orderDetailsRequestDTO);
        } else {
            loggerObj.info("Invalid Parameters Inside Data Access getRefNoTransactionDetail");

            responseDto.setErrorMessage("TieUp 204: Invalid Parameters");
            responseDto.setmBoolean(true);
            responsedtoList.add((responseDto));
            return responsedtoList;
        }

        loggerObj.info(queryMapObj.get("queryString"));
        responsedtoList = fnExecuteQuery("", queryMapObj.get("queryString"), OrderDetailsResponseDTO.class);

        if (!responsedtoList.isEmpty()) {
            if (orderDetailsRequestDTO.getToDate() != null && orderDetailsRequestDTO.getFromDate() != null) {
                loggerObj.info("if");
                loggerObj.info("Query executed successfully, " + responsedtoList);
            } else {
                loggerObj.info("else");
                responseDto.setmBoolean(false);
                responsedtoList.clear();
                responsedtoList.add((responseDto));
                loggerObj.info("Query executed successfully, " + responsedtoList);
            }
        } else {
            loggerObj.info("Query executed successfully but returns empty list");

            responseDto.setErrorMessage(queryMapObj.get("errorMessage"));
            responseDto.setmBoolean(true);
            responsedtoList.clear();
            responsedtoList.add((responseDto));
        }
        return responsedtoList;
    }

    public List<OrderDetailsResponseDTO> getAgentOrderInformation(OrderDetailsRequestDTO orderDetailsRequestDTO) throws Exception {
        loggerObj.info("The 'getAgentOrderInformation' service method was called.");

        Map<String, String> queryMapObj = null;
        OrderDetailsResponseDTO responseDto = new OrderDetailsResponseDTO();
        List<OrderDetailsResponseDTO> responsedtoList = new ArrayList<>();

        loggerObj.info("getAgentCode: " + orderDetailsRequestDTO.getAgentCode());

        if (!utilityObj.nullToEmptyStr(orderDetailsRequestDTO.getAgentCode()).equals("")) {
            loggerObj.info("Request on getAgentOrderInformation with Agent Code");
            queryMapObj = dbQueries.getAgentOrderDetailsQry(orderDetailsRequestDTO);
        } else {
            loggerObj.info("Invalid Parameters Inside Data Access getAgentOrderInformation");

            responseDto.setErrorMessage("TieUp 204: Invalid Parameters");
            responseDto.setmBoolean(true);
            responsedtoList.add((responseDto));
            return responsedtoList;
        }

        loggerObj.info(queryMapObj.get("queryString"));
        responsedtoList = fnExecuteQuery("", queryMapObj.get("queryString"), OrderDetailsResponseDTO.class);

        if (!responsedtoList.isEmpty()) {
            if (!utilityObj.nullToEmptyStr(orderDetailsRequestDTO.getAgentCode()).equals("")) {
                loggerObj.info("if");
                /*responseDto.setAgentId(responsedtoList.get(0).getAgentId());
                responsedtoList.clear();
                responsedtoList.add((responseDto));*/
                loggerObj.info("Query executed successfully, " + responsedtoList);
            } else {
                loggerObj.info("else");
                responseDto.setmBoolean(false);
                responsedtoList.clear();
                responsedtoList.add((responseDto));
                loggerObj.info("Query executed successfully, " + responsedtoList);
            }
        } else {
            loggerObj.info("Query executed successfully but returns empty list");

            responseDto.setErrorMessage(queryMapObj.get("errorMessage"));
            responseDto.setmBoolean(true);
            responsedtoList.clear();
            responsedtoList.add((responseDto));
        }
        return responsedtoList;
    }

    public List<CommissionUpdateResDTO> updateCommAdv(CommissionUpdateReqDTO commissionUpdateReqDTO) throws Exception {
        Map<String,String> queryMapObj = null;
        CommissionUpdateResDTO responsedto = new CommissionUpdateResDTO();

        queryMapObj = dbQueries.updateCommissionAdvQry(commissionUpdateReqDTO);
        List<CommissionUpdateResDTO> responsedtoList = new ArrayList<>();
        loggerObj.info(queryMapObj.get("queryString"));
        int n = fnExecuteUpdate(queryMapObj.get("queryString") , "");

        if (n > 0) {
            loggerObj.info("Query executed successfully, Data updated in DB");
            responsedto.setMessage("TIEUP 200: Data Updated Successfully");
            responsedto.setmBoolean(false);
        }
        else {
            loggerObj.info("Data not updated, return with mBoolean : true and error message");
            responsedto.setErrorMessage(queryMapObj.get("errorMessage"));
            responsedto.setmBoolean(true);
        }
        responsedtoList.add(responsedto);
        return responsedtoList;
    }

    public List<CommissionUpdateResDTO> updateAgentComDetails(CommissionUpdateReqDTO commissionUpdateReqDTO) throws Exception {
        Map<String,String> queryMapObj = null;
        CommissionUpdateResDTO responseDto = new CommissionUpdateResDTO();
        List<CommissionUpdateResDTO> responsedtoList = new ArrayList<>();


        if (commissionUpdateReqDTO.getCommission() != null && !utilityObj.nullToEmptyStr(commissionUpdateReqDTO.getAgentCode()).equals("")) {
            queryMapObj = dbQueries.updateAgentCommQry(commissionUpdateReqDTO);
            loggerObj.info(queryMapObj.get("queryString"));
        }
        else {
            loggerObj.info("Invalid Parameters please try again with valid parameters");
            responseDto.setMessage("TIEUP 201: Invalid Parameters");
            responseDto.setmBoolean(true);
            responsedtoList.add(responseDto);
            return responsedtoList;
        }

        int n = fnExecuteUpdate(queryMapObj.get("queryString") , "");
        if (n > 0) {
            loggerObj.info("Query executed successfully, Data updated in DB");
            responseDto.setMessage("TIEUP 200: Data Updated Successfully");
            responseDto.setmBoolean(false);
        }
        else {
            loggerObj.info("Data not updated, return with mBoolean : true and error message");
            responseDto.setErrorMessage(queryMapObj.get("errorMessage"));
            responseDto.setmBoolean(true);
        }
        responsedtoList.add(responseDto);
        return responsedtoList;
    }

    /**
     * fnExecuteQuery method creates the connection by calling the getConnectionByBranch method of datasource class, then create the statement and then query is executed. ResultSet is passed as a parameter to fnLoadResultSetIntoObject method to convert the Resultset into Dto.
     *
     * @param <T>
     * @param query
     * @return List of Dto which are formed by the ResultSet.
     */
    public <T> List<T> fnExecuteQuery(String branchCode, String query, Class<T> type)
            throws Exception {

        List<T> listObj = new ArrayList<>();
        Connection connection;
            connection = datasources.getTieUpConnection();

        try (
                Statement statement = connection.createStatement();
                ResultSet rs = statement.executeQuery(query);) {
            while (rs.next()) {
                T t = type.getDeclaredConstructor().newInstance();
                utilityObj.loadResultSetIntoObject(rs, t);
                listObj.add(t);
            }
        }
        return listObj;
    }

    /**
     * fnExecuteUpdate method creates the connection by calling the getTieUpConnection method of datasource class, then create the statement and then query is executed.
     *
     * @param queryStr
     * @return Total Number of rows affected/updated by function.
     */
    public int fnExecuteUpdate(String queryStr, String branchCode) throws Exception {

        int rowsAffected = 0;
            try (Connection connection = datasources.getTieUpConnection();
                 Statement statement = connection.createStatement();) {
                loggerObj.info("My SQL Query: " + queryStr);
                rowsAffected = statement.executeUpdate(queryStr);
                loggerObj.info("EXE..." + rowsAffected);
            }
        return rowsAffected;
    }

    /**
     * fnExecuteUpdate method creates the connection by calling the getTieUpConnection method of datasource class, then create the statement and then query is executed.
     *
     * @param queryStr
     * @return Total Number of rows affected/updated by function.
     */
    public int fnExecuteUpdate(String queryStr) throws Exception {

        int rowsAffected = 0;
            try (Connection connection = datasources.getTieUpConnection();
                 Statement statement = connection.createStatement();) {
                loggerObj.info("My SQL Query: " + queryStr);
                rowsAffected = statement.executeUpdate(queryStr);
                loggerObj.info("EXE..." + rowsAffected);
            }
        return rowsAffected;
    }
}
