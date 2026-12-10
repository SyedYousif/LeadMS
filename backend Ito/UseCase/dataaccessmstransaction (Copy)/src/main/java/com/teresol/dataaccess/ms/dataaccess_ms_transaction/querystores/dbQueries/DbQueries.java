package com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.dbQueries;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.CommissionUpdateReqDTO;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.CustomerDetailRequestDTO;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.OrderDetailsRequestDTO;

import javax.enterprise.context.RequestScoped;
import java.util.HashMap;
import java.util.Map;

@RequestScoped
public class DbQueries {

    public Map<String, String> getCustomerOrderDetailsQry(CustomerDetailRequestDTO customerDetailRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "SELECT\n" +
                "    o.ORD_NUM,\n" +
                "    o.ORD_AMOUNT\n" +
                "FROM\n" +
                "    ORDERS o\n" +
                "JOIN\n" +
                "    CUSTOMER c ON o.CUST_CODE = c.CUST_CODE\n" +
                "JOIN\n" +
                "    AGENTS a ON o.AGENT_CODE = a.AGENT_CODE\n" +
                "WHERE\n" +
                "    o.ORD_DATE >= '"+ customerDetailRequestDTO.getFromDate() +"'\n" +
                "   AND o.ORD_DATE <= '"+ customerDetailRequestDTO.getToDate() +"';";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: No Data Updated Against FROM DATE =" + customerDetailRequestDTO.getFromDate() + "And TO DATE = " + customerDetailRequestDTO.getToDate());
        return queryMapObj;
    }
    public Map<String, String> getOrderDetailsQry(OrderDetailsRequestDTO orderDetailsRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "SELECT\n" +
                "    o.ORD_NUM,\n" +
                "    o.ORD_AMOUNT,\n" +
                "    o.ADVANCE_AMOUNT,\n" +
                "    o.ORD_DATE,\n" +
                "    c.CUST_CODE,\n" +
                "    c.CUST_NAME,\n" +
                "    c.CUST_CITY,\n" +
                "    c.WORKING_AREA AS CUST_WORKING_AREA,\n" +
                "    c.CUST_COUNTRY,\n" +
                "    c.GRADE,\n" +
                "    c.OPENING_AMT,\n" +
                "    c.RECEIVE_AMT,\n" +
                "    c.PAYMENT_AMT,\n" +
                "    c.OUTSTANDING_AMT,\n" +
                "    c.PHONE_NO AS CUST_PHONE_NO,\n" +
                "    a.AGENT_CODE,\n" +
                "    a.AGENT_NAME,\n" +
                "    a.WORKING_AREA AS AGENT_WORKING_AREA,\n" +
                "    a.COMMISSION,\n" +
                "    a.PHONE_NO AS AGENT_PHONE_NO,\n" +
                "    a.COUNTRY AS AGENT_COUNTRY,\n" +
                "    o.ORD_DESCRIPTION\n" +
                "FROM\n" +
                "    ORDERS o\n" +
                "JOIN\n" +
                "    CUSTOMER c ON o.CUST_CODE = c.CUST_CODE\n" +
                "JOIN\n" +
                "    AGENTS a ON o.AGENT_CODE = a.AGENT_CODE\n" +
                "WHERE\n" +
                "    o.ORD_DATE >= '"+ orderDetailsRequestDTO.getFromDate() +"'\n" +
                "   AND o.ORD_DATE <= '"+ orderDetailsRequestDTO.getToDate() +"';";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: No Data Updated Against FROM DATE =" + orderDetailsRequestDTO.getFromDate() + "And TO DATE = " + orderDetailsRequestDTO.getToDate());
        return queryMapObj;
    }

    public Map<String, String> updateCommissionAdvQry(CommissionUpdateReqDTO commissionUpdateReqDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "UPDATE AGENTS SET COMMISSION = COMMISSION * 1.1 WHERE AGENT_CODE IN ( SELECT DISTINCT o.AGENT_CODE FROM ORDERS o WHERE o.ADVANCE_AMOUNT > "+ commissionUpdateReqDTO.getAdvanceAmount() +" );";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: No Data Updated Against Advance Amount = " + commissionUpdateReqDTO.getAdvanceAmount());
        return queryMapObj;
    }

    public Map<String, String> getAgentOrderDetailsQry(OrderDetailsRequestDTO orderDetailsRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "SELECT\n" +
                "    o.ORD_NUM,\n" +
                "    o.ORD_AMOUNT,\n" +
                "    o.ADVANCE_AMOUNT,\n" +
                "    o.ORD_DATE,\n" +
                "    c.CUST_CODE,\n" +
                "    c.CUST_NAME,\n" +
                "    c.CUST_CITY,\n" +
                "    c.WORKING_AREA AS CUST_WORKING_AREA,\n" +
                "    c.CUST_COUNTRY,\n" +
                "    c.GRADE,\n" +
                "    c.OPENING_AMT,\n" +
                "    c.RECEIVE_AMT,\n" +
                "    c.PAYMENT_AMT,\n" +
                "    c.OUTSTANDING_AMT,\n" +
                "    c.PHONE_NO AS CUST_PHONE_NO,\n" +
                "    a.AGENT_CODE,\n" +
                "    a.AGENT_NAME,\n" +
                "    a.WORKING_AREA AS AGENT_WORKING_AREA,\n" +
                "    a.COMMISSION,\n" +
                "    a.PHONE_NO AS AGENT_PHONE_NO,\n" +
                "    a.COUNTRY AS AGENT_COUNTRY,\n" +
                "    o.ORD_DESCRIPTION\n" +
                "FROM\n" +
                "    ORDERS o\n" +
                "JOIN\n" +
                "    CUSTOMER c ON o.CUST_CODE = c.CUST_CODE\n" +
                "JOIN\n" +
                "    AGENTS a ON o.AGENT_CODE = a.AGENT_CODE\n" +
                "WHERE\n" +
                "    a.AGENT_CODE = '"+ orderDetailsRequestDTO.getAgentCode() +"';";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 201: No Data Found Against Agent Code = " + orderDetailsRequestDTO.getAgentCode());
        return queryMapObj;
    }

    public Map<String, String> updateAgentCommQry(CommissionUpdateReqDTO commissionUpdateReqDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "UPDATE AGENTS SET COMMISSION = "+ commissionUpdateReqDTO.getCommission() +" WHERE AGENT_CODE = '"+ commissionUpdateReqDTO.getAgentCode() +"';";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: No Data Updated Against AGENT_CODE = " + commissionUpdateReqDTO.getAgentCode());
        return queryMapObj;
    }
}
