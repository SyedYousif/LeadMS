package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;
/**
 * import libraries:
 * javax.ws.rs.QueryParam:                          Defines that Request is passed as query params.
 * jackson.annotation.JsonInclude:               JsonInclude will exclude all the serialized data members which are null.
 * javax.validation.constraints.NotNull:             Validates that the particular data member should not be Null.
 * javax.validation.constraints.NotBlank;            Validates that the particular data member should not be Blank.
 * java.math.BigDecimal                                 math library used to handle data type of decimal type
 * java.sql.Timestamp;                               Datatype which is used to get value from database which are stored as DateTime
 */

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.validation.constraints.NotNull;
import javax.ws.rs.QueryParam;
import java.math.BigDecimal;

/**
 * TransactionDetailPostRequestDto Class mainly contains all the request properties of the Transaction Details microservice
 * Class Names: TransactionDetailPostRequestDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionDetailPostRequestDto {

    /**
     * All Data members which are part of the request of Transaction Detail Post Request
     */
    @NotNull(message = "Branch Code Must Not Be Null")
    @QueryParam("branchCode")
    public String branchCode;


    @QueryParam("applicantIdType")
    public String applicantIdType;

    @QueryParam("dated")
    public String dated;

    @QueryParam("bankCode")
    public Long bankCode;

    @QueryParam("transactionNo")
    public String transactionNo;

    @QueryParam("exchangeCode")
    public String exchangeCode;

    @QueryParam("agentId")
    public Long agentId;

    @QueryParam("referenceNo")
    public String referenceNo;

    @QueryParam("transactionMode")
    public Long transactionMode;

    @QueryParam("onlineStatus")
    public String onlineStatus;

    @QueryParam("statusCode")
    public String statusCode;

    @QueryParam("fileName")
    public String fileName;

    @QueryParam("sessionId")
    public String sessionId;

    @QueryParam("beneficiaryAcc")
    public String beneficiaryAcc;

    @QueryParam("amountFcy")
    public BigDecimal amountFcy;

    @QueryParam("amount")
    public BigDecimal amount;

    @QueryParam("beneficiaryAccTitle")
    public String beneficiaryAccTitle;

    @QueryParam("beneficiaryIdType")
    public Long beneficiaryIdType;

    @QueryParam("beneficiaryNo")
    public String beneficiaryNo;

    @QueryParam("serviceUserId")
    public String serviceUserId;

    @QueryParam("servicePassword")
    public String servicePassword;

    @QueryParam("responseCode")
    public String responseCode;

    @QueryParam("responseDes")
    public String responseDes;

    @QueryParam("beneficiaryCellNo")
    public String beneficiaryCellNo;

    @QueryParam("entryMode")
    public String entryMode;

    @QueryParam("beneficiaryName")
    public String beneficiaryName;

    @QueryParam("beneficiaryAddress")
    public String beneficiaryAddress;

    @QueryParam("applicantName")
    public String applicantName;

    @QueryParam("applicantAddress")
    public String applicantAddress;



    @QueryParam("applicantIdNo")
    public String applicantIdNo;

    @QueryParam("applicantCellNo")
    public String applicantCellNo;

    @QueryParam("applicantIDNoExpiryDate")
    public String applicantIDNoExpiryDate;

    @QueryParam("applicantIdNoIssueDate")
    public String applicantIdNoIssueDate;

    @QueryParam("applicantNationality")
    public String applicantNationality;

    @QueryParam("applicantDob")
    public String applicantDob;

    @QueryParam("applicantPlacedOfBirth")
    public String applicantPlacedOfBirth;

    @QueryParam("applicantLegalCountry")
    public Long applicantLegalCountry;

    @QueryParam("BeneficiaryBranchName")
    public String BeneficiaryBranchName;

    @QueryParam("beneficiaryCity")
    public Integer beneficiaryCity;

    @QueryParam("beneficiaryCountry")
    public Long beneficiaryCountry;

    @QueryParam("purposeOfTransaction")
    public String purposeOfTransaction;

    @QueryParam("sourceOfIncome")
    public String sourceOfIncome;

    @QueryParam("deliveryMode")
    public Long deliveryMode;

    @QueryParam("relationship")
    public String relationship;

    @QueryParam("currencyId")
    public Integer currencyId;

    @QueryParam("tranAmount")
    public BigDecimal tranAmount;

    @QueryParam("smsResponse")
    public String smsResponse;

    @QueryParam("valId")
    public Long valId;

    @QueryParam("ibftBeneDocIden")
    public String ibftBeneDocIden;

    @QueryParam("sourceId")
    public Integer sourceId;

    @QueryParam("source")
    public String source;

    @QueryParam("bulkTransaction")
    public Integer bulkTransaction;

    @QueryParam("uniqueRefNo")
    public String uniqueRefNo;

    @QueryParam("pin")
    public String pin;

    @QueryParam("orderNo")
    public String orderNo;

    @QueryParam("date")
    public String date;

    @QueryParam("time")
    public String time;

    @QueryParam("amountPkr")
    public BigDecimal amountPkr;

    @QueryParam("originCurrency")
    public String originCurrency;

    @QueryParam("isIban")
    public Integer isIban;

    @QueryParam("titleFetchSessionId")
    public String titleFetchSessionId;

    @QueryParam("beneficiaryIdNo")
    public String beneficiaryIdNo;


    @QueryParam("senderName")
    public String senderName;

    @QueryParam("senderAddress")
    public String senderAddress;

    @QueryParam("senderCellNo")
    public String senderCellNo;

    @QueryParam("senderIdNo")
    public String senderIdNo;

    @QueryParam("senderIdType")
    public String senderIdType;


    @QueryParam("senderIdExpDate")
    public String senderIdExpDate;

    @QueryParam("senderIdIssueDate")
    public String senderIdIssueDate;

    @QueryParam("senderNationality")
    public String senderNationality;

    @QueryParam("senderDob")
    public String senderDob;

    @QueryParam("senderPlacedOfBirth")
    public String senderPlacedOfBirth;

    @QueryParam("senderLegalCountry")
    public Long senderLegalCountry;

    @QueryParam("senderLegalCountryName")
    public String senderLegalCountryName;

    @QueryParam("beneficiaryCountryName")
    public String beneficiaryCountryName;

    @QueryParam("isActive")
    public Boolean isActive;

    @QueryParam("serviceName")
    public String serviceName;

    @QueryParam("datetm")
    public String datetm;

    @QueryParam("tieUpCode")
    public String tieUpCode;

    @QueryParam("decription")
    public String decription;

    @QueryParam("serviceResponse")
    public String serviceResponse;

    @QueryParam("exception")
    public String exception ;

    @QueryParam("extra")
    public String extra;

    @QueryParam("agentCode")
    public String agentCode;

    @QueryParam("userId")
    public String userId;
    @QueryParam("activity")
    public String activity;
    @QueryParam("machineName")
    public String machineName;
    @QueryParam("webPage")
    public String webPage;
    @QueryParam("purposeDescription")
    public String purposeDescription;
    @QueryParam("transactionId")
    public String transactionId;

    /**
     * toString method of class variables
     */
    @Override
    public String toString() {
        return "TransactionDetailPostRequestDto{" +
                "branchCode='" + branchCode + '\'' +
                ", applicantIdType='" + applicantIdType + '\'' +
                ", dated='" + dated + '\'' +
                ", bankCode=" + bankCode +
                ", transactionNo='" + transactionNo + '\'' +
                ", exchangeCode='" + exchangeCode + '\'' +
                ", agentId=" + agentId +
                ", referenceNo='" + referenceNo + '\'' +
                ", transactionMode=" + transactionMode +
                ", onlineStatus='" + onlineStatus + '\'' +
                ", statusCode='" + statusCode + '\'' +
                ", fileName='" + fileName + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", beneficiaryAcc='" + beneficiaryAcc + '\'' +
                ", amountFcy=" + amountFcy +
                ", amount=" + amount +
                ", beneficiaryAccTitle='" + beneficiaryAccTitle + '\'' +
                ", beneficiaryIdType=" + beneficiaryIdType +
                ", beneficiaryNo='" + beneficiaryNo + '\'' +
                ", serviceUserId='" + serviceUserId + '\'' +
                ", servicePassword='" + servicePassword + '\'' +
                ", responseCode='" + responseCode + '\'' +
                ", responseDes='" + responseDes + '\'' +
                ", beneficiaryCellNo='" + beneficiaryCellNo + '\'' +
                ", entryMode='" + entryMode + '\'' +
                ", beneficiaryName='" + beneficiaryName + '\'' +
                ", beneficiaryAddress='" + beneficiaryAddress + '\'' +
                ", applicantName='" + applicantName + '\'' +
                ", applicantAddress='" + applicantAddress + '\'' +
                ", applicantIdNo='" + applicantIdNo + '\'' +
                ", applicantCellNo='" + applicantCellNo + '\'' +
                ", applicantIDNoExpiryDate='" + applicantIDNoExpiryDate + '\'' +
                ", applicantIdNoIssueDate='" + applicantIdNoIssueDate + '\'' +
                ", applicantNationality='" + applicantNationality + '\'' +
                ", applicantDob='" + applicantDob + '\'' +
                ", applicantPlacedOfBirth='" + applicantPlacedOfBirth + '\'' +
                ", applicantLegalCountry=" + applicantLegalCountry +
                ", BeneficiaryBranchName='" + BeneficiaryBranchName + '\'' +
                ", beneficiaryCity=" + beneficiaryCity +
                ", beneficiaryCountry=" + beneficiaryCountry +
                ", purposeOfTransaction='" + purposeOfTransaction + '\'' +
                ", sourceOfIncome='" + sourceOfIncome + '\'' +
                ", deliveryMode=" + deliveryMode +
                ", relationship='" + relationship + '\'' +
                ", currencyId=" + currencyId +
                ", tranAmount=" + tranAmount +
                ", smsResponse='" + smsResponse + '\'' +
                ", valId=" + valId +
                ", ibftBeneDocIden='" + ibftBeneDocIden + '\'' +
                ", sourceId=" + sourceId +
                ", source='" + source + '\'' +
                ", bulkTransaction=" + bulkTransaction +
                ", uniqueRefNo='" + uniqueRefNo + '\'' +
                ", pin='" + pin + '\'' +
                ", orderNo='" + orderNo + '\'' +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", amountPkr=" + amountPkr +
                ", originCurrency='" + originCurrency + '\'' +
                ", isIban=" + isIban +
                ", titleFetchSessionId='" + titleFetchSessionId + '\'' +
                ", beneficiaryIdNo='" + beneficiaryIdNo + '\'' +
                ", senderName='" + senderName + '\'' +
                ", senderAddress='" + senderAddress + '\'' +
                ", senderCellNo='" + senderCellNo + '\'' +
                ", senderIdNo='" + senderIdNo + '\'' +
                ", senderIdType='" + senderIdType + '\'' +
                ", senderIdExpDate='" + senderIdExpDate + '\'' +
                ", senderIdIssueDate='" + senderIdIssueDate + '\'' +
                ", senderNationality='" + senderNationality + '\'' +
                ", senderDob='" + senderDob + '\'' +
                ", senderPlacedOfBirth='" + senderPlacedOfBirth + '\'' +
                ", senderLegalCountry=" + senderLegalCountry +
                ", senderLegalCountryName='" + senderLegalCountryName + '\'' +
                ", beneficiaryCountryName='" + beneficiaryCountryName + '\'' +
                ", isActive=" + isActive +
                ", serviceName='" + serviceName + '\'' +
                ", datetm='" + datetm + '\'' +
                ", tieUpCode='" + tieUpCode + '\'' +
                ", decription='" + decription + '\'' +
                ", serviceResponse='" + serviceResponse + '\'' +
                ", exception='" + exception + '\'' +
                ", extra='" + extra + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", userId='" + userId + '\'' +
                ", activity='" + activity + '\'' +
                ", machineName='" + machineName + '\'' +
                ", webPage='" + webPage + '\'' +
                ", purposeDescription='" + purposeDescription + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getApplicantIdType() {
        return applicantIdType;
    }

    public void setApplicantIdType(String applicantIdType) {
        this.applicantIdType = applicantIdType;
    }

    /**
     * All Setter Getter methods of the Data Members.
     */




    public String getDated() {
        return dated;
    }

    public void setDated(String dated) {
        this.dated = dated;
    }

    public Long getBankCode() {
        return bankCode;
    }

    public void setBankCode(Long bankCode) {
        this.bankCode = bankCode;
    }

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getExchangeCode() {
        return exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode;
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public Long getTransactionMode() {
        return transactionMode;
    }

    public void setTransactionMode(Long transactionMode) {
        this.transactionMode = transactionMode;
    }

    public String getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(String onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getBeneficiaryAcc() {
        return beneficiaryAcc;
    }

    public void setBeneficiaryAcc(String beneficiaryAcc) {
        this.beneficiaryAcc = beneficiaryAcc;
    }

    public BigDecimal getAmountFcy() {
        return amountFcy;
    }

    public void setAmountFcy(BigDecimal amountFcy) {
        this.amountFcy = amountFcy;
    }

    public String getBeneficiaryAccTitle() {
        return beneficiaryAccTitle;
    }

    public void setBeneficiaryAccTitle(String beneficiaryAccTitle) {
        this.beneficiaryAccTitle = beneficiaryAccTitle;
    }

    public Long getBeneficiaryIdType() {
        return beneficiaryIdType;
    }

    public void setBeneficiaryIdType(Long beneficiaryIdType) {
        this.beneficiaryIdType = beneficiaryIdType;
    }

    public String getBeneficiaryNo() {
        return beneficiaryNo;
    }

    public void setBeneficiaryNo(String beneficiaryNo) {
        this.beneficiaryNo = beneficiaryNo;
    }

    public String getServiceUserId() {
        return serviceUserId;
    }

    public void setServiceUserId(String serviceUserId) {
        this.serviceUserId = serviceUserId;
    }

    public String getServicePassword() {
        return servicePassword;
    }

    public void setServicePassword(String servicePassword) {
        this.servicePassword = servicePassword;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDes() {
        return responseDes;
    }

    public void setResponseDes(String responseDes) {
        this.responseDes = responseDes;
    }

    public String getBeneficiaryCellNo() {
        return beneficiaryCellNo;
    }

    public void setBeneficiaryCellNo(String beneficiaryCellNo) {
        this.beneficiaryCellNo = beneficiaryCellNo;
    }

    public String getEntryMode() {
        return entryMode;
    }

    public void setEntryMode(String entryMode) {
        this.entryMode = entryMode;
    }

    public String getBeneficiaryName() {
        return beneficiaryName;
    }

    public void setBeneficiaryName(String beneficiaryName) {
        this.beneficiaryName = beneficiaryName;
    }

    public String getBeneficiaryAddress() {
        return beneficiaryAddress;
    }

    public void setBeneficiaryAddress(String beneficiaryAddress) {
        this.beneficiaryAddress = beneficiaryAddress;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getApplicantAddress() {
        return applicantAddress;
    }

    public void setApplicantAddress(String applicantAddress) {
        this.applicantAddress = applicantAddress;
    }




    public String getApplicantIdNo() {
        return applicantIdNo;
    }

    public void setApplicantIdNo(String applicantIdNo) {
        this.applicantIdNo = applicantIdNo;
    }

    public String getApplicantCellNo() {
        return applicantCellNo;
    }

    public void setApplicantCellNo(String applicantCellNo) {
        this.applicantCellNo = applicantCellNo;
    }

    public String getApplicantIDNoExpiryDate() {
        return applicantIDNoExpiryDate;
    }

    public void setApplicantIDNoExpiryDate(String applicantIDNoExpiryDate) {
        this.applicantIDNoExpiryDate = applicantIDNoExpiryDate;
    }

    public String getApplicantIdNoIssueDate() {
        return applicantIdNoIssueDate;
    }

    public void setApplicantIdNoIssueDate(String applicantIdNoIssueDate) {
        this.applicantIdNoIssueDate = applicantIdNoIssueDate;
    }

    public String getApplicantNationality() {
        return applicantNationality;
    }

    public void setApplicantNationality(String applicantNationality) {
        this.applicantNationality = applicantNationality;
    }

    public String getApplicantDob() {
        return applicantDob;
    }

    public void setApplicantDob(String applicantDob) {
        this.applicantDob = applicantDob;
    }

    public String getApplicantPlacedOfBirth() {
        return applicantPlacedOfBirth;
    }

    public void setApplicantPlacedOfBirth(String applicantPlacedOfBirth) {
        this.applicantPlacedOfBirth = applicantPlacedOfBirth;
    }

    public Long getApplicantLegalCountry() {
        return applicantLegalCountry;
    }

    public void setApplicantLegalCountry(Long applicantLegalCountry) {
        this.applicantLegalCountry = applicantLegalCountry;
    }

    public String getBeneficiaryBranchName() {
        return BeneficiaryBranchName;
    }

    public void setBeneficiaryBranchName(String beneficiaryBranchName) {
        BeneficiaryBranchName = beneficiaryBranchName;
    }

    public Integer getBeneficiaryCity() {
        return beneficiaryCity;
    }

    public void setBeneficiaryCity(Integer beneficiaryCity) {
        this.beneficiaryCity = beneficiaryCity;
    }

    public Long getBeneficiaryCountry() {
        return beneficiaryCountry;
    }

    public void setBeneficiaryCountry(Long beneficiaryCountry) {
        this.beneficiaryCountry = beneficiaryCountry;
    }

    public String getPurposeOfTransaction() {
        return purposeOfTransaction;
    }

    public void setPurposeOfTransaction(String purposeOfTransaction) {
        this.purposeOfTransaction = purposeOfTransaction;
    }

    public String getSourceOfIncome() {
        return sourceOfIncome;
    }

    public void setSourceOfIncome(String sourceOfIncome) {
        this.sourceOfIncome = sourceOfIncome;
    }

    public Long getDeliveryMode() {
        return deliveryMode;
    }

    public void setDeliveryMode(Long deliveryMode) {
        this.deliveryMode = deliveryMode;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public Integer getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(Integer currencyId) {
        this.currencyId = currencyId;
    }

    public BigDecimal getTranAmount() {
        return tranAmount;
    }

    public void setTranAmount(BigDecimal tranAmount) {
        this.tranAmount = tranAmount;
    }

    public String getSmsResponse() {
        return smsResponse;
    }

    public void setSmsResponse(String smsResponse) {
        this.smsResponse = smsResponse;
    }

    public Long getValId() {
        return valId;
    }

    public void setValId(Long valId) {
        this.valId = valId;
    }

    public String getIbftBeneDocIden() {
        return ibftBeneDocIden;
    }

    public void setIbftBeneDocIden(String ibftBeneDocIden) {
        this.ibftBeneDocIden = ibftBeneDocIden;
    }

    public Integer getSourceId() {
        return sourceId;
    }

    public void setSourceId(Integer sourceId) {
        this.sourceId = sourceId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Integer getBulkTransaction() {
        return bulkTransaction;
    }

    public void setBulkTransaction(Integer bulkTransaction) {
        this.bulkTransaction = bulkTransaction;
    }

    public String getUniqueRefNo() {
        return uniqueRefNo;
    }

    public void setUniqueRefNo(String uniqueRefNo) {
        this.uniqueRefNo = uniqueRefNo;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public BigDecimal getAmountPkr() {
        return amountPkr;
    }

    public void setAmountPkr(BigDecimal amountPkr) {
        this.amountPkr = amountPkr;
    }

    public String getOriginCurrency() {
        return originCurrency;
    }

    public void setOriginCurrency(String originCurrency) {
        this.originCurrency = originCurrency;
    }

    public Integer getIsIban() {
        return isIban;
    }

    public void setIsIban(Integer isIban) {
        this.isIban = isIban;
    }

    public String getTitleFetchSessionId() {
        return titleFetchSessionId;
    }

    public void setTitleFetchSessionId(String titleFetchSessionId) {
        this.titleFetchSessionId = titleFetchSessionId;
    }

    public String getBeneficiaryIdNo() {
        return beneficiaryIdNo;
    }

    public void setBeneficiaryIdNo(String beneficiaryIdNo) {
        this.beneficiaryIdNo = beneficiaryIdNo;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderAddress() {
        return senderAddress;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public String getSenderCellNo() {
        return senderCellNo;
    }

    public void setSenderCellNo(String senderCellNo) {
        this.senderCellNo = senderCellNo;
    }

    public String getSenderIdNo() {
        return senderIdNo;
    }

    public void setSenderIdNo(String senderIdNo) {
        this.senderIdNo = senderIdNo;
    }

    public String getSenderIdType() {
        return senderIdType;
    }

    public void setSenderIdType(String senderIdType) {
        this.senderIdType = senderIdType;
    }

    public String getSenderIdExpDate() {
        return senderIdExpDate;
    }

    public void setSenderIdExpDate(String senderIdExpDate) {
        this.senderIdExpDate = senderIdExpDate;
    }

    public String getSenderIdIssueDate() {
        return senderIdIssueDate;
    }

    public void setSenderIdIssueDate(String senderIdIssueDate) {
        this.senderIdIssueDate = senderIdIssueDate;
    }

    public String getSenderNationality() {
        return senderNationality;
    }

    public void setSenderNationality(String senderNationality) {
        this.senderNationality = senderNationality;
    }

    public String getSenderDob() {
        return senderDob;
    }

    public void setSenderDob(String senderDob) {
        this.senderDob = senderDob;
    }

    public String getSenderPlacedOfBirth() {
        return senderPlacedOfBirth;
    }

    public void setSenderPlacedOfBirth(String senderPlacedOfBirth) {
        this.senderPlacedOfBirth = senderPlacedOfBirth;
    }

    public Long getSenderLegalCountry() {
        return senderLegalCountry;
    }

    public void setSenderLegalCountry(Long senderLegalCountry) {
        this.senderLegalCountry = senderLegalCountry;
    }

    public String getSenderLegalCountryName() {
        return senderLegalCountryName;
    }

    public void setSenderLegalCountryName(String senderLegalCountryName) {
        this.senderLegalCountryName = senderLegalCountryName;
    }

    public String getBeneficiaryCountryName() {
        return beneficiaryCountryName;
    }

    public void setBeneficiaryCountryName(String beneficiaryCountryName) {
        this.beneficiaryCountryName = beneficiaryCountryName;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDatetm() {
        return datetm;
    }

    public void setDatetm(String datetm) {
        this.datetm = datetm;
    }

    public String getTieUpCode() {
        return tieUpCode;
    }

    public void setTieUpCode(String tieUpCode) {
        this.tieUpCode = tieUpCode;
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription;
    }

    public String getServiceResponse() {
        return serviceResponse;
    }

    public void setServiceResponse(String serviceResponse) {
        this.serviceResponse = serviceResponse;
    }

    public String getException() {
        return exception;
    }

    public void setException(String exception) {
        this.exception = exception;
    }

    public String getExtra() {
        return extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public String getWebPage() {
        return webPage;
    }

    public void setWebPage(String webPage) {
        this.webPage = webPage;
    }

    public String getPurposeDescription() {
        return purposeDescription;
    }

    public void setPurposeDescription(String purposeDescription) {
        this.purposeDescription = purposeDescription;
    }

}
