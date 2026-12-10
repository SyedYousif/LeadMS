package com.teresol.core.api.core_api_tieup.dto;

/**
 * import libraries:
 * javax.ws.rs.QueryParam:                          Defines that Request is passed as query params.
 * jackson.annotation.JsonInclude:               JsonInclude will exclude all the serialized data members which are null.
 * javax.validation.constraints.NotNull:             Validates that the particular data member should not be Null.
 */

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.validation.constraints.NotNull;
import javax.ws.rs.QueryParam;
import java.sql.Timestamp;

/**
 * TransactionDetailRequestDto Class mainly contains all the request properties of the Transaction Details microservice
 * Class Names: TransactionDetailRequestDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionDetailRequestDto {
    /**
     * All Data members which are part of the request of Transaction Detail Request
     */


    @NotNull(message = "Branch Code Must Not Be Null")
    @QueryParam("branchCode")
    public String branchCode ;

    @QueryParam("queryFlag")
    public Boolean queryFlag ;



    @QueryParam("amount")
    public double amount;

    @QueryParam("exchangeCode")
    private String  exchangeCode;

    @QueryParam("transactionMode")
    private int transactionMode;

    @QueryParam("tranType")
    private String tranType;

    @QueryParam("agentId")
    private Integer agentId;


    @QueryParam("dated")
    private String dated;

    @QueryParam("onlineStatus")
    private String  onlineStatus;

    @QueryParam("deliveryMode")
    private Long  deliveryMode;


    @QueryParam("statusCode")
    private String  statusCode;

    @QueryParam("referenceNo")
    private String referenceNo;

    @QueryParam("tranStatus")
    private Integer tranStatus;

    @QueryParam("sourceId")
    private Integer sourceId;


    @QueryParam("isActive")
    private Integer isActive;

    @QueryParam("rsponse_code")
    private Long rsponse_code;

    @QueryParam("flag")
    private boolean flag;

    @QueryParam("deliveryModeStart")
    private String deliveryModeStart;

    @QueryParam("deliveryModeEnd")
    private String deliveryModeEnd;

    @QueryParam("startDate")
    private String startDate;

    @QueryParam("noOfMonth")
    private String noOfMonth;

    @QueryParam("uniqueReferenceNumber")
    private String uniqueReferenceNumber;

    @QueryParam("toDate")
    private Timestamp toDate;

    @QueryParam("fromDate")
    private Timestamp fromDate;

    @QueryParam("queryCode")
    private String queryCode;

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public Boolean getQueryFlag() {
        return queryFlag;
    }

    public void setQueryFlag(Boolean queryFlag) {
        this.queryFlag = queryFlag;
    }

    /**
     * All Setter Getter methods of the Data Members.
     */

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getExchangeCode() {
        return exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode;
    }

    public int getTransactionMode() {
        return transactionMode;
    }

    public void setTransactionMode(int transactionMode) {
        this.transactionMode = transactionMode;
    }

    public Integer getAgentId() {
        return agentId;
    }

    public void setAgentId(Integer agentId) {
        this.agentId = agentId;
    }

    public String getDated() {
        return dated;
    }

    public void setDated(String dated) {
        this.dated = dated;
    }

    public String getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(String onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public Long getDeliveryMode() {
        return deliveryMode;
    }

    public void setDeliveryMode(Long deliveryMode) {
        this.deliveryMode = deliveryMode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public Integer getTranStatus() {
        return tranStatus;
    }

    public void setTranStatus(Integer tranStatus) {
        this.tranStatus = tranStatus;
    }

    public Integer getSourceId() {
        return sourceId;
    }

    public void setSourceId(Integer sourceId) {
        this.sourceId = sourceId;
    }

    public Integer getIsActive() {
        return isActive;
    }

    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }

    public Long getRsponse_code() {
        return rsponse_code;
    }

    public void setRsponse_code(Long rsponse_code) {
        this.rsponse_code = rsponse_code;
    }

    public Boolean getFlag() {
        return flag;
    }

    public void setFlag(Boolean flag) {
        this.flag = flag;
    }

    public String getDeliveryModeStart() {
        return deliveryModeStart;
    }

    public void setDeliveryModeStart(String deliveryModeStart) {
        this.deliveryModeStart = deliveryModeStart;
    }

    public String getDeliveryModeEnd() {
        return deliveryModeEnd;
    }

    public void setDeliveryModeEnd(String deliveryModeEnd) {
        this.deliveryModeEnd = deliveryModeEnd;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getNoOfMonth() {
        return noOfMonth;
    }

    public void setNoOfMonth(String noOfMonth) {
        this.noOfMonth = noOfMonth;
    }

    public String getUniqueReferenceNumber() {
        return uniqueReferenceNumber;
    }

    public void setUniqueReferenceNumber(String uniqueReferenceNumber) {
        this.uniqueReferenceNumber = uniqueReferenceNumber;
    }

    public String getTranType() {
        return tranType;
    }

    public void setTranType(String tranType) {
        this.tranType = tranType;
    }

    public Timestamp getToDate() {
        return toDate;
    }

    public void setToDate(Timestamp toDate) {
        this.toDate = toDate;
    }

    public Timestamp getFromDate() {
        return fromDate;
    }

    public void setFromDate(Timestamp fromDate) {
        this.fromDate = fromDate;
    }

    public String getQueryCode() {
        return queryCode;
    }

    public void setQueryCode(String queryCode) {
        this.queryCode = queryCode;
    }

    @Override
    public String toString() {
        return "TransactionDetailRequestDto{" +
                "branchCode='" + branchCode + '\'' +
                ", queryFlag=" + queryFlag +
                ", amount=" + amount +
                ", exchangeCode='" + exchangeCode + '\'' +
                ", transactionMode=" + transactionMode +
                ", tranType='" + tranType + '\'' +
                ", agentId=" + agentId +
                ", dated='" + dated + '\'' +
                ", onlineStatus='" + onlineStatus + '\'' +
                ", deliveryMode=" + deliveryMode +
                ", statusCode='" + statusCode + '\'' +
                ", referenceNo='" + referenceNo + '\'' +
                ", tranStatus=" + tranStatus +
                ", sourceId=" + sourceId +
                ", isActive=" + isActive +
                ", rsponse_code=" + rsponse_code +
                ", flag=" + flag +
                ", deliveryModeStart='" + deliveryModeStart + '\'' +
                ", deliveryModeEnd='" + deliveryModeEnd + '\'' +
                ", startDate='" + startDate + '\'' +
                ", noOfMonth='" + noOfMonth + '\'' +
                ", uniqueReferenceNumber='" + uniqueReferenceNumber + '\'' +
                ", toDate=" + toDate +
                ", fromDate=" + fromDate +
                ", queryCode='" + queryCode + '\'' +
                '}';
    }
}
