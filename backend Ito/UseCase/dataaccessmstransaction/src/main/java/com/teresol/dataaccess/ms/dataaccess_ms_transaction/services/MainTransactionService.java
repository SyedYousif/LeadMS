package com.teresol.dataaccess.ms.dataaccess_ms_transaction.services;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.*;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.empQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.empinsertQuery;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries.employeeQueries;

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

    @Inject 
    empinsertQuery empinsertQuery;

    @Inject 
    employeeQueries employeeQueries;

    @Inject 
    empQuery empQuery;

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

    @Inject
    Utility utilityObj;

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

    public List<empdetresDTO> getEmployeeInformation(EmployeeDetailRequestDTO EmployeeDetailRequestDTOO) throws Exception {
        loggerObj.info("The 'getEmployeeInformation' service method was called.");

        Map<String, String> queryMapObj = null;
        //empdetresDTO responseDto = new empdetresDTO();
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
