package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;

import java.sql.Date;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class OrderDetailsResponseDTO {
    @Table(column = "ORD_NUM")
    @ResponseParam(name = "ordNum")
    private Integer ordNum;

    @Table(column = "ORD_AMOUNT")
    @ResponseParam(name = "ordAmount")
    private Integer ordAmount;

    @Table(column = "ADVANCE_AMOUNT")
    @ResponseParam(name = "advanceAmount")
    private Integer advanceAmount;

    @Table(column = "ORD_DATE")
    @ResponseParam(name = "ordDate")
    private Date ordDate;

    @Table(column = "CUST_CODE")
    @ResponseParam(name = "custCode")
    private String custCode;

    @Table(column = "CUST_NAME")
    @ResponseParam(name = "custName")
    private String custName;

    @Table(column = "CUST_CITY")
    @ResponseParam(name = "custCity")
    private String custCity;

    @Table(column = "CUST_WORKING_AREA")
    @ResponseParam(name = "custWorkingArea")
    private String custWorkingArea;

    @Table(column = "CUST_COUNTRY")
    @ResponseParam(name = "custCountry")
    private String custCountry;

    @Table(column = "GRADE")
    @ResponseParam(name = "grade")
    private Integer grade;

    @Table(column = "OPENING_AMT")
    @ResponseParam(name = "openingAmt")
    private Integer openingAmt;

    @Table(column = "RECEIVE_AMT")
    @ResponseParam(name = "receiveAmt")
    private Integer receiveAmt;

    @Table(column = "PAYMENT_AMT")
    @ResponseParam(name = "paymentAmt")
    private Integer paymentAmt;

    @Table(column = "OUTSTANDING_AMT")
    @ResponseParam(name = "outstandingAmt")
    private Integer outstandingAmt;

    @Table(column = "CUST_PHONE_NO")
    @ResponseParam(name = "custPhoneNo")
    private String custPhoneNo;

    @Table(column = "AGENT_CODE")
    @ResponseParam(name = "agentCode")
    private String agentCode;

    @Table(column = "AGENT_NAME")
    @ResponseParam(name = "agentName")
    private String agentName;

    @Table(column = "AGENT_WORKING_AREA")
    @ResponseParam(name = "agentWorkingArea")
    private String agentWorkingArea;

    @Table(column = "COMMISSION")
    @ResponseParam(name = "commission")
    private Integer commission;

    @Table(column = "AGENT_PHONE_NO")
    @ResponseParam(name = "agentPhoneNo")
    private String agentPhoneNo;

    @Table(column = "AGENT_COUNTRY")
    @ResponseParam(name = "agentCountry")
    private String agentCountry;

    @Table(column = "ORD_DESCRIPTION")
    @ResponseParam(name = "ordDescription")
    private String ordDescription;

    private String errorMessage;
    private boolean mBoolean;

    public Integer getOrdNum() {
        return ordNum;
    }

    public void setOrdNum(Integer ordNum) {
        this.ordNum = ordNum;
    }

    public Integer getOrdAmount() {
        return ordAmount;
    }

    public void setOrdAmount(Integer ordAmount) {
        this.ordAmount = ordAmount;
    }

    public Integer getAdvanceAmount() {
        return advanceAmount;
    }

    public void setAdvanceAmount(Integer advanceAmount) {
        this.advanceAmount = advanceAmount;
    }

    public Date getOrdDate() {
        return ordDate;
    }

    public void setOrdDate(Date ordDate) {
        this.ordDate = ordDate;
    }

    public String getCustCode() {
        return custCode;
    }

    public void setCustCode(String custCode) {
        this.custCode = custCode;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getCustCity() {
        return custCity;
    }

    public void setCustCity(String custCity) {
        this.custCity = custCity;
    }

    public String getCustWorkingArea() {
        return custWorkingArea;
    }

    public void setCustWorkingArea(String custWorkingArea) {
        this.custWorkingArea = custWorkingArea;
    }

    public String getCustCountry() {
        return custCountry;
    }

    public void setCustCountry(String custCountry) {
        this.custCountry = custCountry;
    }

    public Integer getGrade() {
        return grade;
    }

    public void setGrade(Integer grade) {
        this.grade = grade;
    }

    public Integer getOpeningAmt() {
        return openingAmt;
    }

    public void setOpeningAmt(Integer openingAmt) {
        this.openingAmt = openingAmt;
    }

    public Integer getReceiveAmt() {
        return receiveAmt;
    }

    public void setReceiveAmt(Integer receiveAmt) {
        this.receiveAmt = receiveAmt;
    }

    public Integer getPaymentAmt() {
        return paymentAmt;
    }

    public void setPaymentAmt(Integer paymentAmt) {
        this.paymentAmt = paymentAmt;
    }

    public Integer getOutstandingAmt() {
        return outstandingAmt;
    }

    public void setOutstandingAmt(Integer outstandingAmt) {
        this.outstandingAmt = outstandingAmt;
    }

    public String getCustPhoneNo() {
        return custPhoneNo;
    }

    public void setCustPhoneNo(String custPhoneNo) {
        this.custPhoneNo = custPhoneNo;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentWorkingArea() {
        return agentWorkingArea;
    }

    public void setAgentWorkingArea(String agentWorkingArea) {
        this.agentWorkingArea = agentWorkingArea;
    }

    public Integer getCommission() {
        return commission;
    }

    public void setCommission(Integer commission) {
        this.commission = commission;
    }

    public String getAgentPhoneNo() {
        return agentPhoneNo;
    }

    public void setAgentPhoneNo(String agentPhoneNo) {
        this.agentPhoneNo = agentPhoneNo;
    }

    public String getAgentCountry() {
        return agentCountry;
    }

    public void setAgentCountry(String agentCountry) {
        this.agentCountry = agentCountry;
    }

    public String getOrdDescription() {
        return ordDescription;
    }

    public void setOrdDescription(String ordDescription) {
        this.ordDescription = ordDescription;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public boolean ismBoolean() {
        return mBoolean;
    }

    public void setmBoolean(boolean mBoolean) {
        this.mBoolean = mBoolean;
    }

    @Override
    public String toString() {
        return "OrderDetailsResponseDTO{" +
                "ordNum=" + ordNum +
                ", ordAmount=" + ordAmount +
                ", advanceAmount=" + advanceAmount +
                ", ordDate=" + ordDate +
                ", custCode='" + custCode + '\'' +
                ", custName='" + custName + '\'' +
                ", custCity='" + custCity + '\'' +
                ", custWorkingArea='" + custWorkingArea + '\'' +
                ", custCountry='" + custCountry + '\'' +
                ", grade=" + grade +
                ", openingAmt=" + openingAmt +
                ", receiveAmt=" + receiveAmt +
                ", paymentAmt=" + paymentAmt +
                ", outstandingAmt=" + outstandingAmt +
                ", custPhoneNo='" + custPhoneNo + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", agentName='" + agentName + '\'' +
                ", agentWorkingArea='" + agentWorkingArea + '\'' +
                ", commission=" + commission +
                ", agentPhoneNo='" + agentPhoneNo + '\'' +
                ", agentCountry='" + agentCountry + '\'' +
                ", ordDescription='" + ordDescription + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", mBoolean=" + mBoolean +
                '}';
    }
}
