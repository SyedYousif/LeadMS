package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

/**
 * import libraries:
 * jackson.annotation.JsonInclude:                      JsonInclude will exclude all the serialized data members which are null.
 * java.math.BigDecimal                                 math library used to handle data type of decimal type
 * java.sql.Timestamp;                               Datatype which is used to get value from database which are stored as DateTime
 */

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * TransactionDetailResponseDto Class mainly contains all the response properties of the Transaction Details microservice
 * Class Names: TransactionDetailResponseDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class TransactionDetailResponseDto {

    /**
     * All Data members which are part of the response of Transaction Detail Response
     */
    @Table(column="sumTrans")
    private BigDecimal sumTrans;

    @Table(column="countTrans")
    private  Integer countTrans;

    private	String errorMessage;

    private Boolean mboolean;

    @Table(column="rsponse_code")
    private Long rsponse_code;

    @Table(column="S_NO")
    private Long sNo;
    @Table(column="Date")
    private String date;

    @Table(column="Time")
    private String time;

    @Table(column="PIN")
    private String pin;

    @Table(column="Source")
    private Integer source;

    @Table(column="Origin_Currency")
    private String originCurrency;



    @Table(column = "TitleFetch_SessionID")
    private String titleFetchSessionId;
    @Table(column = "Unique_Ref_No")
    private String uniqueRefNo;
    @Table(column = "Amount_PKR")
    private BigDecimal amountPkr;
    @Table(column = "BeneficiaryAcc")
    private String beneficiaryAcc;

    @Table(column = "BeneficiaryCellNo")
    private String beneficiaryCellNo;
    @Table(column = "Beneficiary_Name")
    private String beneficiaryName;

    @Table(column = "BeneficiaryName")
    private String beneficiarName;

    @Table(column = "BeneficiaryAddress")
    private String beneficiaryAddress;
    @Table(column = "Beneficiary_ID_No")
    private String beneficiaryIdNo;

    @Table(column = "Sender_Name")
    private String senderName;
    @Table(column = "Sender_Address")
    private String senderAddress;
    @Table(column = "Sender_Cell_No")
    private String senderCellNo;
    @Table(column = "Sender_ID_Type")
    private String senderIdType;
    @Table(column = "Sender_ID_No")
    private String senderIdNo;

    @Table(column = "EntryMode")
    private String entryMode;

    @Table(column = "Sender_ID_Exp_Date")
    private Timestamp senderIdExpDate;
    @Table(column = "Sender_ID_Issue_Date")
    private Timestamp senderIdIssueDate;
    @Table(column = "Sender_Nationality")
    private String senderNationality;
    @Table(column = "Sender_DOB")
    private Timestamp senderDob;
    @Table(column = "Sender_PlacedOfBirth")
    private String senderPlacedOfBirth;
    @Table(column = "Sender_LegalCountry")
    private Long senderLegalCountry;
    @Table(column = "BeneficiaryBranchName")
    private String beneficiaryBranchName;
    @Table(column = "BeneficiaryCity")
    private Integer beneficiaryCity;

    @Table(column = "PurposeOfTransaction")
    private String purposeOfTransaction;
    @Table(column = "SourceOfIncome")
    private String sourceOfIncome;


    @Table(column = "Sender_LegalCountryName")
    private String senderLegalCountryName;
    @Table(column = "BeneficiaryCountryName")
    private String beneficiaryCountryName;
    @Table(column = "Tran_Status")
    private Integer tranStatus;
    @Table(column = "TitleFetch_Status")
    private Integer titleFetchStatus;
    @Table(column = "TitleFetch_ResponseCode")
    private String titleFetchResponseCode;
    @Table(column = "FT_Status")
    private Integer ftStatus;
    @Table(column = "FT_ResponseCode")
    private String ftResponseCode;
    @Table(column = "Offline_Status")
    private Integer offlineStatus;
    @Table(column = "Offline_ResponseCode")
    private String offlineResponseCode;
    @Table(column = "PaidMark_Status")
    private Integer paidMarkStatus;
    @Table(column = "IsRetry")
    private Integer isRetry;
    @Table(column = "IsActive")
    @ResponseParam(name = "isActive")
    private Boolean isActive;
    @Table(column = "IsResponse")
    private Boolean isResponse;
    @Table(column = "OrderNo")
    private String orderNo;
    @Table(column = "StatusUpdateUserId")
    private String statusUpdateUserId;
    @Table(column = "StatusUpdateDate")
    private Timestamp statusUpdateDate;
    @Table(column = "StatusUpdateAuthUserId")
    private String statusUpdateAuthUserId;
    @Table(column = "StatusUpdateAuthDate")
    private Timestamp statusUpdateAuthDate;
    @Table(column = "StatusUpdateAuthRemark")
    private String statusUpdateAuthRemark;
    @Table(column="agentId")
    @ResponseParam(name = "agentId")
    private Long agentId;
    @Table(column="ReferenceNo")
    @ResponseParam(name = "referenceNo")
    private String referenceNo;
    @Table(column="StatusCode")
    @ResponseParam(name = "statusCode")
    private String statusCode;
    @Table(column="TransactionId")
    private Long transactionId;

    @Table(column="REMITHOMETranNO")
    @ResponseParam(name = "remitHomeTranNo")
    private Long remitHomeTranNo;

    @Table(column="ReceiveTranRef")
    @ResponseParam(name = "receiveTranRef")
    private String receiveTranRef;

    @Table(column="RemittingEntityCode")
    @ResponseParam(name = "remittingEntityCode")
    private String remittingEntityCode;

    @Table(column="RESPONSEMessage")
    @ResponseParam(name = "responseMessage")
    private String responseMessage;

    @Table(column="UNIQUEREFNUMBER")
    @ResponseParam(name = "uniqueRefNumber")
    private String uniqueRefNumber;

    @Table(column="TRANSACTIONDATE")
    @ResponseParam(name = "transactionDate")
    private String transactionDate;

    @Table(column="ApplicantContactNo")
    @ResponseParam(name = "applicantContactNo")
    private String applicantContactNo;

    @Table(column="OrignatingCurrency")
    @ResponseParam(name = "orignatingCurrency")
    private String orignatingCurrency;

    @Table(column="BookedAmount")
    @ResponseParam(name = "bookedAmount")
    private BigDecimal bookedAmount;

    @Table(column="BeneficiaryContactNo")
    @ResponseParam(name = "beneficiaryContactNo")
    private String beneficiaryContactNo;

    @Table(column="BeneficiaryMobile")
    @ResponseParam(name = "beneficiaryMobile")
    private String beneficiaryMobile;

    @Table(column="BeneficiaryCNIC")
    @ResponseParam(name = "beneficiaryCnic")
    private String beneficiaryCnic;

    @Table(column="PayoutAmount")
    @ResponseParam(name = "payoutAmount")
    private BigDecimal payoutAmount;

    @Table(column="PayoutCurrency")
    @ResponseParam(name = "payoutCurrency")
    private String payoutCurrency;

    @Table(column="RemitMode")
    @ResponseParam(name = "remitMode")
    private String remitMode;

    @Table(column="RemittingEntityName")
    @ResponseParam(name = "remittingEntityName")
    private String remittingEntityName;

    @Table(column="Status")
    @ResponseParam(name = "status")
    private String status;

    @Table(column="RemitterID")
    @ResponseParam(name = "remitterId")
    private String remitterId;

    @Table(column="IsTransactionLock")
    @ResponseParam(name = "isTransactionLock")
    private Boolean isTransactionLock;

    @Table(column="RemitPurpose")
    @ResponseParam(name = "remitPurpose")
    private String remitPurpose;


    @Table(column="ExchangeCode")
    @ResponseParam(name = "exchangeCode")
    private String  exchangeCode;

    @Table(column="StatusUpdateRemark")
    @ResponseParam(name = "statusUpdateRemark")
    private String statusUpdateRemark;

//    @Table(column="BeneficiaryAcc")
//    @ResponseParam(name = "beneficiaryAcc")
//    private String beneficiaryAcc;
    @Table(column="Dated")
    @ResponseParam(name = "dated")
    private Timestamp dated;

    @Table(column="TransactionNo")
    @ResponseParam(name = "transactionNo")
    private String transactionNo;
    @Table(column="AgentName")
    @ResponseParam(name = "agentName")
    private String agentName;
    @Table(column="TransactionMode")
    @ResponseParam(name = "transactionMode")
    private Integer transactionMode;
//    @Table(column="EntryMode")
//    @ResponseParam(name = "entryMode")
//    private String entryMode;
//    @Table(column="OnlineStatus")
//    @ResponseParam(name = "onlineStatus")
//    private String onlineStatus;
    @Table(column="FileName")
    @ResponseParam(name = "fileName")
    private String fileName;
    @Table(column="SessionID")
    @ResponseParam(name = "sessionId")
    private String sessionId;
    @Table(column="Amount")
    @ResponseParam(name = "amount")
    private BigDecimal amount;
//    @Table(column="BeneficiaryAccTitle")
//    @ResponseParam(name = "beneficiaryAccTitle")
//    private String beneficiaryAccTitle;
    @Table(column="BeneficiaryID")
    @ResponseParam(name = "beneficiaryId")
    private String beneficiaryId;
    @Table(column="BankName")
    @ResponseParam(name = "bankName")
    private String bankName;
//    @Table(column="BeneficiaryIdType")
//    @ResponseParam(name = "beneficiaryIdType")
//    private String beneficiaryIdType;
//    @Table(column="BeneficiaryCellNo")
//    @ResponseParam(name = "beneficiaryCellNo")
//    private String beneficiaryCellNo;
    @Table(column="BeneficiaryNo")
    @ResponseParam(name = "beneficiaryNo")
    private String beneficiaryNo;
//    @Table(column="BeneficiaryName")
//    @ResponseParam(name = "beneficiaryName")
//    private String beneficiaryName;
//    @Table(column="BeneficiaryAddress")
//    @ResponseParam(name = "beneficiaryAddress")
//    private String beneficiaryAddress;
    @Table(column="ServiceUserId")
    @ResponseParam(name = "serviceUserId")
    private String serviceUserId;

    @Table(column="SERVICEID")
    @ResponseParam(name = "serviceId")
    private String serviceId;
    @Table(column="ServicePassword")
    @ResponseParam(name = "servicePassword")
    private String servicePassword;
    @Table(column="ResponseCode")
    @ResponseParam(name = "responseCode")
    private String responseCode;
    @Table(column="RESPONSEDESC")
    @ResponseParam(name = "responseDes")
    private String responseDes;
    @Table(column="ApplicantName")
    @ResponseParam(name = "applicantName")
    private String applicantName;
    @Table(column="ApplicantAddress")
    @ResponseParam(name = "applicantAddress")
    private String applicantAddress;
    @Table(column="ApplicantIDType")
    @ResponseParam(name = "applicantIdType")
    private String applicantIdType;
    @Table(column="ApplicantIDNo")
    @ResponseParam(name = "applicantIdNo")
    private String applicantIdNo;
    @Table(column="ApplicantCellNo")
    @ResponseParam(name = "applicantCellNo")
    private String applicantCellNo;
    @Table(column="ApplicantIDNoExpiryDate")
    @ResponseParam(name = "applicantIdNoExpiryDate")
    private Timestamp applicantIdNoExpiryDate;
    @Table(column="ApplicantIDNoIssueDate")
    @ResponseParam(name = "applicantIdNoIssueDate")
    private Timestamp applicantIdNoIssueDate;
    @Table(column="ApplicantDOB")
    @ResponseParam(name = "applicantDob")
    private Timestamp applicantDob;
    @Table(column="ApplicantNationality")
    @ResponseParam(name = "applicantNationality")
    private String applicantNationality;
    @Table(column="ApplicantPlacedOfBirth")
    @ResponseParam(name = "applicantPlacedOfBirth")
    private String applicantPlacedOfBirth;
    @Table(column="applicantcountry")
    @ResponseParam(name = "applicantCountry")
    private String applicantCountry;

//    @Table(column="BeneficiaryBranchName")
//    @ResponseParam(name = "beneficiaryBranchName")
//    private String beneficiaryBranchName;
//    @Table(column="BeneficiaryCity")
//    @ResponseParam(name = "beneficiaryCity")
//    private Integer beneficiaryCity;

    @Table(column="BeneCityCode")
    @ResponseParam(name = "beneCityCode")
    private Integer beneCityCode;
    @Table(column="BeneCountryCode")
    @ResponseParam(name = "beneCountryCode")
    private Integer beneCountryCode;
    @Table(column="Valid")
    @ResponseParam(name = "valid")
    private Integer valid;
//    @Table(column="Relationship")
//    @ResponseParam(name = "relationship")
//    private String relationship;
    @Table(column="CurrencyName")
    @ResponseParam(name = "currencyName")
    private String currencyName;
    @Table(column="smsresponse")
    @ResponseParam(name = "smsResponse")
    private String smsResponse;
    @Table(column="AttemptCount")
    @ResponseParam(name = "attemptCount")
    private String attemptCount;

    @Table(column="processtrandate")
    @ResponseParam(name = "processTranDate")
    private Timestamp processTranDate;

    @Table(column="TranAmount")
    @ResponseParam(name = "tranAmount")
    private Integer tranAmount;
//    @Table(column="SourceOfIncome")
//    @ResponseParam(name = "sourceOfIncome")
//    private String sourceOfIncome;
//    @Table(column="PurposeOfTransaction")
//    @ResponseParam(name = "purposeOfTransaction")
//    private String purposeOfTransaction;
    @Table(column="IBANNumber")
    @ResponseParam(name = "ibanNumber")
    private String ibanNumber;
    @Table(column="Location")
    @ResponseParam(name = "location")
    private String location;
    @Table(column="ibftBeneDecIden")
    @ResponseParam(name = "ibftBeneDecIden")
    private String ibftBeneDecIden;
    @Table(column="ITRS_CODE")
    @ResponseParam(name = "itrsCode")
    private Integer itrsCode;
    @Table(column="TieUpDescription")
    @ResponseParam(name = "tieUpDescription")
    private String tieUpDescription;
    @Table(column="CCY_NAME")
    @ResponseParam(name = "ccyName")
    private String ccyName;
    @Table(column = "BeneficiaryCountryDesc")
    private String beneficiaryCountryDesc;


    @Table(column = "BeneficiaryCityDesc")
    private String beneficiaryCityDesc;

    @Table(column="AgentCode")
    @ResponseParam(name = "agentCode")
    private String agentCode;


    @Table(column="MBM_UNIQUEREFNO")
    @ResponseParam(name = "mbmUniqueReferenceNumber")
    private String mbmUniqueReferenceNumber;
    @Table(column="PFB_FIBNCODE_REMT")
    @ResponseParam(name = "pfbFibnCodeRemt")
    private String pfbFibnCodeRemt;
    @Table(column="MBM_STATUSCODE")
    @ResponseParam(name = "mbmStatusCode")
    private String mbmStatusCode;
    @Table(column="FIN_MAPCODE")
    @ResponseParam(name = "finMapCode")
    private String finMapCode;
    @Table(column="MBM_REMARKS")
    @ResponseParam(name = "mbmRemarks")
    private String mbmRemarks;


    // NEW COLUMNS

    @Table(column="COMPANY_ID")
    @ResponseParam(name = "companyId")
    private String companyId;

    @Table(column="TIEUP_USER_ID")
    @ResponseParam(name = "tieUpUserId")
    private String tieUpUserId;

    @Table(column="TIEUP_PASSWORD")
    @ResponseParam(name = "tieUpPassword")
    private String tieUpPassword;

    @Table(column="TERMINALIP")
    @ResponseParam(name = "terminalIp")
    private String terminalIp;

    @Table(column="BankCode")
    @ResponseParam(name = "bankCode")
    private Integer bankCode;


    @Table(column = "isIBAN")
    @ResponseParam(name = "isIban")
    private Integer isIban;

    @Table(column = "AMOUNT_FCY")
    @ResponseParam(name = "amountFcy")
    private BigDecimal amountFcy;
    @Table(column = "BulkTransaction")
    @ResponseParam(name = "bulkTransaction")
    private Integer bulkTransaction;

    @Table(column = "BENEFICIARYIDTYPE")
    @ResponseParam(name = "beneficiaryIdType")
    private Integer beneficiaryIdType;

    @Table(column = "BENEFICIARYACCTITLE")
    @ResponseParam(name = "beneficiaryAccTitle")
    private String beneficiaryAccTitle;

    @Table(column = "ONLINESTATUS")
    @ResponseParam(name = "onlineStatus")
    private Integer onlineStatus;


    @Table(column="APPLICANTLEGALCOUNTRY")
    @ResponseParam(name = "applicantLegalCountry")
    private Integer applicantLegalCountry;

    @Table(column="BENEFICIARYCOUNTRY")
    @ResponseParam(name = "beneficiaryCountry")
    private String beneficiaryCountry;

    @Table(column = "DELIVERYMODE")
    @ResponseParam(name = "deliveryMode")
    private Integer deliveryMode;

    @Table(column = "Relationship")
    @ResponseParam(name = "deliveryMode")
    private String relationship;

    @Table(column="CurrencyId")
    @ResponseParam(name = "currencyId")
    private BigDecimal currencyId;


    @Table(column="ISCOMPLIANCEAPPROVED")
    @ResponseParam(name = "isComplianceApproved")
    private Integer isComplianceApproved;


    @Table(column="COMPLIANCERECEIVEDATE")
    @ResponseParam(name = "complianceReceiveDate")
    private Timestamp complianceReceiveDate;

    @Table(column="BRANCHTRANSACTIONDATE")
    @ResponseParam(name = "branchTransactionDate")
    private Timestamp branchTransactionDate;

    @Table(column="IBFTBENEDOCIDEN")
    @ResponseParam(name = "ibftBeneDocIden")
    private String ibftBeneDocIden;

    @Table(column="COMMENTS")
    @ResponseParam(name = "comment")
    private String comment;

    @Table(column="SOURCEID")
    @ResponseParam(name = "sourceId")
    private Integer sourceId;

    @Table(column="BNK_DESC")
    @ResponseParam(name = "bnkDesc")
    private String bnkDesc;

    @Table(column="ONLINESTATUS")
    @ResponseParam(name = "onlineStat")
    private String onlineStat;

    @Table(column="CODEDESC")
    @ResponseParam(name = "codeDesc")
    private String codeDesc;

    @Table(column="DELIVERYMODEDESC")
    @ResponseParam(name = "deliveryModeDesc")
    private String deliveryModeDesc;
    @ResponseParam(name = "filename")
    private String filename;
    @ResponseParam(name = "responseDesc")
    private String responseDesc;
    @ResponseParam(name = "applicantPlaceOfBirth")
    private String applicantPlaceOfBirth;
    @ResponseParam(name = "tranType")
    private String tranType;
    @ResponseParam(name = "sourceName")
    private String sourceName;
    @ResponseParam(name = "tieUpCode")
    private String tieUpCode;

    public Integer getSourceId() {
        return sourceId;
    }

    public void setSourceId(Integer sourceId) {
        this.sourceId = sourceId;
    }

    public Integer getIsComplianceApproved() {
        return isComplianceApproved;
    }

    public void setIsComplianceApproved(Integer isComplianceApproved) {
        this.isComplianceApproved = isComplianceApproved;
    }

    public Timestamp getComplianceReceiveDate() {
        return complianceReceiveDate;
    }

    public void setComplianceReceiveDate(Timestamp complianceReceiveDate) {
        this.complianceReceiveDate = complianceReceiveDate;
    }

    public Timestamp getBranchTransactionDate() {
        return branchTransactionDate;
    }

    public void setBranchTransactionDate(Timestamp branchTransactionDate) {
        this.branchTransactionDate = branchTransactionDate;
    }

    public String getIbftBeneDocIden() {
        return ibftBeneDocIden;
    }

    public void setIbftBeneDocIden(String ibftBeneDocIden) {
        this.ibftBeneDocIden = ibftBeneDocIden;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getTieUpUserId() {
        return tieUpUserId;
    }

    public void setTieUpUserId(String tieUpUserId) {
        this.tieUpUserId = tieUpUserId;
    }

    public String getTieUpPassword() {
        return tieUpPassword;
    }

    public void setTieUpPassword(String tieUpPassword) {
        this.tieUpPassword = tieUpPassword;
    }

    public String getTerminalIp() {
        return terminalIp;
    }

    public void setTerminalIp(String terminalIp) {
        this.terminalIp = terminalIp;
    }

    public Integer getIsIban() {
        return isIban;
    }

    public void setIsIban(Integer isIban) {
        this.isIban = isIban;
    }

    public BigDecimal getAmountFcy() {
        return amountFcy;
    }

    public void setAmountFcy(BigDecimal amountFcy) {
        this.amountFcy = amountFcy;
    }

    /**
     * All Setter Getter methods of the Data Members.
     */


    public BigDecimal getSumTrans() {
        return sumTrans;
    }

    public void setSumTrans(BigDecimal sumTrans) {
        this.sumTrans = sumTrans;
    }

    public Integer getCountTrans() {
        return countTrans;
    }

    public void setCountTrans(Integer countTrans) {
        this.countTrans = countTrans;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Boolean getMboolean() {
        return mboolean;
    }

    public void setMboolean(Boolean mboolean) {
        this.mboolean = mboolean;
    }

    public Long getRsponse_code() {
        return rsponse_code;
    }

    public void setRsponse_code(Long rsponse_code) {
        this.rsponse_code = rsponse_code;
    }

    public Long getsNo() {
        return sNo;
    }

    public void setsNo(Long sNo) {
        this.sNo = sNo;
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

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public Integer getSource() {
        return source;
    }

    public void setSource(Integer source) {
        this.source = source;
    }

    public String getOriginCurrency() {
        return originCurrency;
    }

    public void setOriginCurrency(String originCurrency) {
        this.originCurrency = originCurrency;
    }

    public Integer getIban() {
        return isIban;
    }

    public void setIban(Integer iban) {
        isIban = iban;
    }

    public String getTitleFetchSessionId() {
        return titleFetchSessionId;
    }

    public void setTitleFetchSessionId(String titleFetchSessionId) {
        this.titleFetchSessionId = titleFetchSessionId;
    }

    public String getUniqueRefNo() {
        return uniqueRefNo;
    }

    public void setUniqueRefNo(String uniqueRefNo) {
        this.uniqueRefNo = uniqueRefNo;
    }

    public BigDecimal getAmountPkr() {
        return amountPkr;
    }

    public void setAmountPkr(BigDecimal amountPkr) {
        this.amountPkr = amountPkr;
    }

    public String getBeneficiaryAcc() {
        return beneficiaryAcc;
    }

    public void setBeneficiaryAcc(String beneficiaryAcc) {
        this.beneficiaryAcc = beneficiaryAcc;
    }

    public Integer getBulkTransaction() {
        return bulkTransaction;
    }

    public void setBulkTransaction(Integer bulkTransaction) {
        this.bulkTransaction = bulkTransaction;
    }

    public String getBeneficiaryCellNo() {
        return beneficiaryCellNo;
    }

    public void setBeneficiaryCellNo(String beneficiaryCellNo) {
        this.beneficiaryCellNo = beneficiaryCellNo;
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

    public String getBeneficiaryIdNo() {
        return beneficiaryIdNo;
    }

    public void setBeneficiaryIdNo(String beneficiaryIdNo) {
        this.beneficiaryIdNo = beneficiaryIdNo;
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

    public String getApplicantIdType() {
        return applicantIdType;
    }

    public void setApplicantIdType(String applicantIdType) {
        this.applicantIdType = applicantIdType;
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

    public Timestamp getApplicantIdNoExpiryDate() {
        return applicantIdNoExpiryDate;
    }

    public void setApplicantIdNoExpiryDate(Timestamp applicantIdNoExpiryDate) {
        this.applicantIdNoExpiryDate = applicantIdNoExpiryDate;
    }

    public Timestamp getApplicantIdNoIssueDate() {
        return applicantIdNoIssueDate;
    }

    public void setApplicantIdNoIssueDate(Timestamp applicantIdNoIssueDate) {
        this.applicantIdNoIssueDate = applicantIdNoIssueDate;
    }

    public Timestamp getApplicantDob() {
        return applicantDob;
    }

    public void setApplicantDob(Timestamp applicantDob) {
        this.applicantDob = applicantDob;
    }

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getBnkDesc() {
        return bnkDesc;
    }

    public void setBnkDesc(String bnkDesc) {
        this.bnkDesc = bnkDesc;
    }

    public String getOnlineStat() {
        return onlineStat;
    }

    public void setOnlineStat(String onlineStat) {
        this.onlineStat = onlineStat;
    }

    public String getCodeDesc() {
        return codeDesc;
    }

    public void setCodeDesc(String codeDesc) {
        this.codeDesc = codeDesc;
    }

    public String getDeliveryModeDesc() {
        return deliveryModeDesc;
    }

    public void setDeliveryModeDesc(String deliveryModeDesc) {
        this.deliveryModeDesc = deliveryModeDesc;
    }

    public String getApplicantNationality() {
        return applicantNationality;
    }

    public void setApplicantNationality(String applicantNationality) {
        this.applicantNationality = applicantNationality;
    }

    public String getApplicantPlacedOfBirth() {
        return applicantPlacedOfBirth;
    }

    public void setApplicantPlacedOfBirth(String applicantPlacedOfBirth) {
        this.applicantPlacedOfBirth = applicantPlacedOfBirth;
    }

    public String getApplicantCountry() {
        return applicantCountry;
    }

    public void setApplicantCountry(String applicantCountry) {
        this.applicantCountry = applicantCountry;
    }

    public Integer getApplicantLegalCountry() {
        return applicantLegalCountry;
    }

    public void setApplicantLegalCountry(Integer applicantLegalCountry) {
        this.applicantLegalCountry = applicantLegalCountry;
    }

    public String getBeneficiaryCountry() {
        return beneficiaryCountry;
    }

    public void setBeneficiaryCountry(String beneficiaryCountry) {
        this.beneficiaryCountry = beneficiaryCountry;
    }

    public Integer getBeneCityCode() {
        return beneCityCode;
    }

    public void setBeneCityCode(Integer beneCityCode) {
        this.beneCityCode = beneCityCode;
    }

    public Integer getBeneCountryCode() {
        return beneCountryCode;
    }

    public void setBeneCountryCode(Integer beneCountryCode) {
        this.beneCountryCode = beneCountryCode;
    }

    public Integer getValid() {
        return valid;
    }

    public void setValid(Integer valid) {
        this.valid = valid;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public void setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public String getSmsResponse() {
        return smsResponse;
    }

    public void setSmsResponse(String smsResponse) {
        this.smsResponse = smsResponse;
    }

    public String getAttemptCount() {
        return attemptCount;
    }

    public void setAttemptCount(String attemptCount) {
        this.attemptCount = attemptCount;
    }

    public BigDecimal getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(BigDecimal currencyId) {
        this.currencyId = currencyId;
    }

    public Timestamp getProcessTranDate() {
        return processTranDate;
    }

    public void setProcessTranDate(Timestamp processTranDate) {
        this.processTranDate = processTranDate;
    }

    public Integer getTranAmount() {
        return tranAmount;
    }

    public void setTranAmount(Integer tranAmount) {
        this.tranAmount = tranAmount;
    }

    public String getIbanNumber() {
        return ibanNumber;
    }

    public void setIbanNumber(String ibanNumber) {
        this.ibanNumber = ibanNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getIbftBeneDecIden() {
        return ibftBeneDecIden;
    }

    public void setIbftBeneDecIden(String ibftBeneDecIden) {
        this.ibftBeneDecIden = ibftBeneDecIden;
    }

    public Integer getItrsCode() {
        return itrsCode;
    }

    public void setItrsCode(Integer itrsCode) {
        this.itrsCode = itrsCode;
    }

    public String getTieUpDescription() {
        return tieUpDescription;
    }

    public void setTieUpDescription(String tieUpDescription) {
        this.tieUpDescription = tieUpDescription;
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



    public String getSenderIdType() {
        return senderIdType;
    }

    public void setSenderIdType(String senderIdType) {
        this.senderIdType = senderIdType;
    }

    public String getSenderIdNo() {
        return senderIdNo;
    }

    public void setSenderIdNo(String senderIdNo) {
        this.senderIdNo = senderIdNo;
    }

    public String getBeneficiaryAccTitle() {
        return beneficiaryAccTitle;
    }

    public void setBeneficiaryAccTitle(String beneficiaryAccTitle) {
        this.beneficiaryAccTitle = beneficiaryAccTitle;
    }

    public String getEntryMode() {
        return entryMode;
    }

    public void setEntryMode(String entryMode) {
        this.entryMode = entryMode;
    }

    public Integer getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(Integer onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public Timestamp getSenderIdExpDate() {
        return senderIdExpDate;
    }

    public void setSenderIdExpDate(Timestamp senderIdExpDate) {
        this.senderIdExpDate = senderIdExpDate;
    }

    public Timestamp getSenderIdIssueDate() {
        return senderIdIssueDate;
    }

    public void setSenderIdIssueDate(Timestamp senderIdIssueDate) {
        this.senderIdIssueDate = senderIdIssueDate;
    }

    public String getSenderNationality() {
        return senderNationality;
    }

    public void setSenderNationality(String senderNationality) {
        this.senderNationality = senderNationality;
    }

    public Timestamp getSenderDob() {
        return senderDob;
    }

    public void setSenderDob(Timestamp senderDob) {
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

    public String getBeneficiaryBranchName() {
        return beneficiaryBranchName;
    }

    public void setBeneficiaryBranchName(String beneficiaryBranchName) {
        this.beneficiaryBranchName = beneficiaryBranchName;
    }

    public Integer getBeneficiaryCity() {
        return beneficiaryCity;
    }

    public void setBeneficiaryCity(Integer beneficiaryCity) {
        this.beneficiaryCity = beneficiaryCity;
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

    public Integer getDeliveryMode() {
        return deliveryMode;
    }

    public void setDeliveryMode(Integer deliveryMode) {
        this.deliveryMode = deliveryMode;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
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

    public Integer getTranStatus() {
        return tranStatus;
    }

    public void setTranStatus(Integer tranStatus) {
        this.tranStatus = tranStatus;
    }

    public Integer getTitleFetchStatus() {
        return titleFetchStatus;
    }

    public void setTitleFetchStatus(Integer titleFetchStatus) {
        this.titleFetchStatus = titleFetchStatus;
    }

    public String getTitleFetchResponseCode() {
        return titleFetchResponseCode;
    }

    public void setTitleFetchResponseCode(String titleFetchResponseCode) {
        this.titleFetchResponseCode = titleFetchResponseCode;
    }

    public Integer getFtStatus() {
        return ftStatus;
    }

    public void setFtStatus(Integer ftStatus) {
        this.ftStatus = ftStatus;
    }

    public String getFtResponseCode() {
        return ftResponseCode;
    }

    public void setFtResponseCode(String ftResponseCode) {
        this.ftResponseCode = ftResponseCode;
    }

    public Integer getOfflineStatus() {
        return offlineStatus;
    }

    public void setOfflineStatus(Integer offlineStatus) {
        this.offlineStatus = offlineStatus;
    }

    public String getOfflineResponseCode() {
        return offlineResponseCode;
    }

    public void setOfflineResponseCode(String offlineResponseCode) {
        this.offlineResponseCode = offlineResponseCode;
    }

    public Integer getPaidMarkStatus() {
        return paidMarkStatus;
    }

    public void setPaidMarkStatus(Integer paidMarkStatus) {
        this.paidMarkStatus = paidMarkStatus;
    }

    public Integer getIsRetry() {
        return isRetry;
    }

    public void setIsRetry(Integer isRetry) {
        this.isRetry = isRetry;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Boolean getResponse() {
        return isResponse;
    }

    public void setResponse(Boolean response) {
        isResponse = response;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getStatusUpdateUserId() {
        return statusUpdateUserId;
    }

    public void setStatusUpdateUserId(String statusUpdateUserId) {
        this.statusUpdateUserId = statusUpdateUserId;
    }

    public Timestamp getStatusUpdateDate() {
        return statusUpdateDate;
    }

    public void setStatusUpdateDate(Timestamp statusUpdateDate) {
        this.statusUpdateDate = statusUpdateDate;
    }

    public String getStatusUpdateAuthUserId() {
        return statusUpdateAuthUserId;
    }

    public void setStatusUpdateAuthUserId(String statusUpdateAuthUserId) {
        this.statusUpdateAuthUserId = statusUpdateAuthUserId;
    }

    public Timestamp getStatusUpdateAuthDate() {
        return statusUpdateAuthDate;
    }

    public void setStatusUpdateAuthDate(Timestamp statusUpdateAuthDate) {
        this.statusUpdateAuthDate = statusUpdateAuthDate;
    }

    public String getStatusUpdateAuthRemark() {
        return statusUpdateAuthRemark;
    }

    public void setStatusUpdateAuthRemark(String statusUpdateAuthRemark) {
        this.statusUpdateAuthRemark = statusUpdateAuthRemark;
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

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getRemitHomeTranNo() {
        return remitHomeTranNo;
    }

    public void setRemitHomeTranNo(Long remitHomeTranNo) {
        this.remitHomeTranNo = remitHomeTranNo;
    }

    public String getReceiveTranRef() {
        return receiveTranRef;
    }

    public void setReceiveTranRef(String receiveTranRef) {
        this.receiveTranRef = receiveTranRef;
    }

    public String getRemittingEntityCode() {
        return remittingEntityCode;
    }

    public void setRemittingEntityCode(String remittingEntityCode) {
        this.remittingEntityCode = remittingEntityCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getUniqueRefNumber() {
        return uniqueRefNumber;
    }

    public void setUniqueRefNumber(String uniqueRefNumber) {
        this.uniqueRefNumber = uniqueRefNumber;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getApplicantContactNo() {
        return applicantContactNo;
    }

    public void setApplicantContactNo(String applicantContactNo) {
        this.applicantContactNo = applicantContactNo;
    }

    public String getOrignatingCurrency() {
        return orignatingCurrency;
    }

    public void setOrignatingCurrency(String orignatingCurrency) {
        this.orignatingCurrency = orignatingCurrency;
    }

    public BigDecimal getBookedAmount() {
        return bookedAmount;
    }

    public void setBookedAmount(BigDecimal bookedAmount) {
        this.bookedAmount = bookedAmount;
    }

    public String getBeneficiaryContactNo() {
        return beneficiaryContactNo;
    }

    public void setBeneficiaryContactNo(String beneficiaryContactNo) {
        this.beneficiaryContactNo = beneficiaryContactNo;
    }

    public String getBeneficiaryMobile() {
        return beneficiaryMobile;
    }

    public void setBeneficiaryMobile(String beneficiaryMobile) {
        this.beneficiaryMobile = beneficiaryMobile;
    }

    public String getBeneficiaryCnic() {
        return beneficiaryCnic;
    }

    public void setBeneficiaryCnic(String beneficiaryCnic) {
        this.beneficiaryCnic = beneficiaryCnic;
    }

    public BigDecimal getPayoutAmount() {
        return payoutAmount;
    }

    public void setPayoutAmount(BigDecimal payoutAmount) {
        this.payoutAmount = payoutAmount;
    }

    public String getPayoutCurrency() {
        return payoutCurrency;
    }

    public void setPayoutCurrency(String payoutCurrency) {
        this.payoutCurrency = payoutCurrency;
    }

    public String getRemitMode() {
        return remitMode;
    }

    public void setRemitMode(String remitMode) {
        this.remitMode = remitMode;
    }

    public String getRemittingEntityName() {
        return remittingEntityName;
    }

    public void setRemittingEntityName(String remittingEntityName) {
        this.remittingEntityName = remittingEntityName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemitterId() {
        return remitterId;
    }

    public void setRemitterId(String remitterId) {
        this.remitterId = remitterId;
    }

    public Boolean getTransactionLock() {
        return isTransactionLock;
    }

    public void setTransactionLock(Boolean transactionLock) {
        isTransactionLock = transactionLock;
    }

    public String getRemitPurpose() {
        return remitPurpose;
    }

    public void setRemitPurpose(String remitPurpose) {
        this.remitPurpose = remitPurpose;
    }

    public String getExchangeCode() {
        return exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode;
    }

    public String getStatusUpdateRemark() {
        return statusUpdateRemark;
    }

    public void setStatusUpdateRemark(String statusUpdateRemark) {
        this.statusUpdateRemark = statusUpdateRemark;
    }

    public Timestamp getDated() {
        return dated;
    }

    public void setDated(Timestamp dated) {
        this.dated = dated;
    }

    public Integer getBankCode() {
        return bankCode;
    }

    public void setBankCode(Integer bankCode) {
        this.bankCode = bankCode;
    }

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public Integer getTransactionMode() {
        return transactionMode;
    }

    public void setTransactionMode(Integer transactionMode) {
        this.transactionMode = transactionMode;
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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(String beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public Integer getBeneficiaryIdType() {
        return beneficiaryIdType;
    }

    public void setBeneficiaryIdType(Integer beneficiaryIdType) {
        this.beneficiaryIdType = beneficiaryIdType;
    }

    public String getSenderCellNo() {
        return senderCellNo;
    }

    public void setSenderCellNo(String senderCellNo) {
        this.senderCellNo = senderCellNo;
    }

    public String getBeneficiarName() {
        return beneficiarName;
    }

    public void setBeneficiarName(String beneficiarName) {
        this.beneficiarName = beneficiarName;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public String getMbmUniqueReferenceNumber() {
        return mbmUniqueReferenceNumber;
    }

    public void setMbmUniqueReferenceNumber(String mbmUniqueReferenceNumber) {
        this.mbmUniqueReferenceNumber = mbmUniqueReferenceNumber;
    }

    public String getPfbFibnCodeRemt() {
        return pfbFibnCodeRemt;
    }

    public void setPfbFibnCodeRemt(String pfbFibnCodeRemt) {
        this.pfbFibnCodeRemt = pfbFibnCodeRemt;
    }

    public String getMbmStatusCode() {
        return mbmStatusCode;
    }

    public void setMbmStatusCode(String mbmStatusCode) {
        this.mbmStatusCode = mbmStatusCode;
    }

    public String getFinMapCode() {
        return finMapCode;
    }

    public void setFinMapCode(String finMapCode) {
        this.finMapCode = finMapCode;
    }

    public String getMbmRemarks() {
        return mbmRemarks;
    }

    public void setMbmRemarks(String mbmRemarks) {
        this.mbmRemarks = mbmRemarks;
    }

    public String getBeneficiaryCountryDesc() {
        return beneficiaryCountryDesc;
    }

    public void setBeneficiaryCountryDesc(String beneficiaryCountryDesc) {
        this.beneficiaryCountryDesc = beneficiaryCountryDesc;
    }

    public String getBeneficiaryCityDesc() {
        return beneficiaryCityDesc;
    }

    public void setBeneficiaryCityDesc(String beneficiaryCityDesc) {
        this.beneficiaryCityDesc = beneficiaryCityDesc;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getResponseDesc() {
        return responseDesc;
    }

    public void setResponseDesc(String responseDesc) {
        this.responseDesc = responseDesc;
    }

    public String getApplicantPlaceOfBirth() {
        return applicantPlaceOfBirth;
    }

    public void setApplicantPlaceOfBirth(String applicantPlaceOfBirth) {
        this.applicantPlaceOfBirth = applicantPlaceOfBirth;
    }

    public String getTranType() {
        return tranType;
    }

    public void setTranType(String tranType) {
        this.tranType = tranType;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getTieUpCode() {
        return tieUpCode;
    }

    public void setTieUpCode(String tieUpCode) {
        this.tieUpCode = tieUpCode;
    }

    public String getCcyName() {
        return ccyName;
    }

    public void setCcyName(String ccyName) {
        this.ccyName = ccyName;
    }

    /**
     * toString method of class variables
     */
    @Override
    public String toString() {
        return "TransactionDetailResponseDto{" +
                "sumTrans=" + sumTrans +
                ", countTrans=" + countTrans +
                ", errorMessage='" + errorMessage + '\'' +
                ", mboolean=" + mboolean +
                ", rsponse_code=" + rsponse_code +
                ", sNo=" + sNo +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", pin='" + pin + '\'' +
                ", source=" + source +
                ", originCurrency='" + originCurrency + '\'' +
                ", titleFetchSessionId='" + titleFetchSessionId + '\'' +
                ", uniqueRefNo='" + uniqueRefNo + '\'' +
                ", amountPkr=" + amountPkr +
                ", beneficiaryAcc='" + beneficiaryAcc + '\'' +
                ", beneficiaryCellNo='" + beneficiaryCellNo + '\'' +
                ", beneficiaryName='" + beneficiaryName + '\'' +
                ", beneficiarName='" + beneficiarName + '\'' +
                ", beneficiaryAddress='" + beneficiaryAddress + '\'' +
                ", beneficiaryIdNo='" + beneficiaryIdNo + '\'' +
                ", senderName='" + senderName + '\'' +
                ", senderAddress='" + senderAddress + '\'' +
                ", senderCellNo='" + senderCellNo + '\'' +
                ", senderIdType='" + senderIdType + '\'' +
                ", senderIdNo='" + senderIdNo + '\'' +
                ", entryMode='" + entryMode + '\'' +
                ", senderIdExpDate=" + senderIdExpDate +
                ", senderIdIssueDate=" + senderIdIssueDate +
                ", senderNationality='" + senderNationality + '\'' +
                ", senderDob=" + senderDob +
                ", senderPlacedOfBirth='" + senderPlacedOfBirth + '\'' +
                ", senderLegalCountry=" + senderLegalCountry +
                ", beneficiaryBranchName='" + beneficiaryBranchName + '\'' +
                ", beneficiaryCity=" + beneficiaryCity +
                ", purposeOfTransaction='" + purposeOfTransaction + '\'' +
                ", sourceOfIncome='" + sourceOfIncome + '\'' +
                ", senderLegalCountryName='" + senderLegalCountryName + '\'' +
                ", beneficiaryCountryName='" + beneficiaryCountryName + '\'' +
                ", tranStatus=" + tranStatus +
                ", titleFetchStatus=" + titleFetchStatus +
                ", titleFetchResponseCode='" + titleFetchResponseCode + '\'' +
                ", ftStatus=" + ftStatus +
                ", ftResponseCode='" + ftResponseCode + '\'' +
                ", offlineStatus=" + offlineStatus +
                ", offlineResponseCode='" + offlineResponseCode + '\'' +
                ", paidMarkStatus=" + paidMarkStatus +
                ", isRetry=" + isRetry +
                ", isActive=" + isActive +
                ", isResponse=" + isResponse +
                ", orderNo='" + orderNo + '\'' +
                ", statusUpdateUserId='" + statusUpdateUserId + '\'' +
                ", statusUpdateDate=" + statusUpdateDate +
                ", statusUpdateAuthUserId='" + statusUpdateAuthUserId + '\'' +
                ", statusUpdateAuthDate=" + statusUpdateAuthDate +
                ", statusUpdateAuthRemark='" + statusUpdateAuthRemark + '\'' +
                ", agentId=" + agentId +
                ", referenceNo='" + referenceNo + '\'' +
                ", statusCode='" + statusCode + '\'' +
                ", transactionId=" + transactionId +
                ", remitHomeTranNo=" + remitHomeTranNo +
                ", receiveTranRef='" + receiveTranRef + '\'' +
                ", remittingEntityCode='" + remittingEntityCode + '\'' +
                ", responseMessage='" + responseMessage + '\'' +
                ", uniqueRefNumber='" + uniqueRefNumber + '\'' +
                ", transactionDate='" + transactionDate + '\'' +
                ", applicantContactNo='" + applicantContactNo + '\'' +
                ", orignatingCurrency='" + orignatingCurrency + '\'' +
                ", bookedAmount=" + bookedAmount +
                ", beneficiaryContactNo='" + beneficiaryContactNo + '\'' +
                ", beneficiaryMobile='" + beneficiaryMobile + '\'' +
                ", beneficiaryCnic='" + beneficiaryCnic + '\'' +
                ", payoutAmount=" + payoutAmount +
                ", payoutCurrency='" + payoutCurrency + '\'' +
                ", remitMode='" + remitMode + '\'' +
                ", remittingEntityName='" + remittingEntityName + '\'' +
                ", status='" + status + '\'' +
                ", remitterId='" + remitterId + '\'' +
                ", isTransactionLock=" + isTransactionLock +
                ", remitPurpose='" + remitPurpose + '\'' +
                ", exchangeCode='" + exchangeCode + '\'' +
                ", statusUpdateRemark='" + statusUpdateRemark + '\'' +
                ", dated=" + dated +
                ", transactionNo='" + transactionNo + '\'' +
                ", agentName='" + agentName + '\'' +
                ", transactionMode=" + transactionMode +
                ", fileName='" + fileName + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", amount=" + amount +
                ", beneficiaryId='" + beneficiaryId + '\'' +
                ", bankName='" + bankName + '\'' +
                ", beneficiaryNo='" + beneficiaryNo + '\'' +
                ", serviceUserId='" + serviceUserId + '\'' +
                ", serviceId='" + serviceId + '\'' +
                ", servicePassword='" + servicePassword + '\'' +
                ", responseCode='" + responseCode + '\'' +
                ", responseDes='" + responseDes + '\'' +
                ", applicantName='" + applicantName + '\'' +
                ", applicantAddress='" + applicantAddress + '\'' +
                ", applicantIdType='" + applicantIdType + '\'' +
                ", applicantIdNo='" + applicantIdNo + '\'' +
                ", applicantCellNo='" + applicantCellNo + '\'' +
                ", applicantIdNoExpiryDate=" + applicantIdNoExpiryDate +
                ", applicantIdNoIssueDate=" + applicantIdNoIssueDate +
                ", applicantDob=" + applicantDob +
                ", applicantNationality='" + applicantNationality + '\'' +
                ", applicantPlacedOfBirth='" + applicantPlacedOfBirth + '\'' +
                ", applicantCountry='" + applicantCountry + '\'' +
                ", beneCityCode=" + beneCityCode +
                ", beneCountryCode=" + beneCountryCode +
                ", valid=" + valid +
                ", currencyName='" + currencyName + '\'' +
                ", smsResponse='" + smsResponse + '\'' +
                ", attemptCount='" + attemptCount + '\'' +
                ", processTranDate=" + processTranDate +
                ", tranAmount=" + tranAmount +
                ", ibanNumber='" + ibanNumber + '\'' +
                ", location='" + location + '\'' +
                ", ibftBeneDecIden='" + ibftBeneDecIden + '\'' +
                ", itrsCode=" + itrsCode +
                ", tieUpDescription='" + tieUpDescription + '\'' +
                ", ccyName='" + ccyName + '\'' +
                ", beneficiaryCountryDesc='" + beneficiaryCountryDesc + '\'' +
                ", beneficiaryCityDesc='" + beneficiaryCityDesc + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", mbmUniqueReferenceNumber='" + mbmUniqueReferenceNumber + '\'' +
                ", pfbFibnCodeRemt='" + pfbFibnCodeRemt + '\'' +
                ", mbmStatusCode='" + mbmStatusCode + '\'' +
                ", finMapCode='" + finMapCode + '\'' +
                ", mbmRemarks='" + mbmRemarks + '\'' +
                ", companyId='" + companyId + '\'' +
                ", tieUpUserId='" + tieUpUserId + '\'' +
                ", tieUpPassword='" + tieUpPassword + '\'' +
                ", terminalIp='" + terminalIp + '\'' +
                ", bankCode=" + bankCode +
                ", isIban=" + isIban +
                ", amountFcy=" + amountFcy +
                ", bulkTransaction=" + bulkTransaction +
                ", beneficiaryIdType=" + beneficiaryIdType +
                ", beneficiaryAccTitle='" + beneficiaryAccTitle + '\'' +
                ", onlineStatus=" + onlineStatus +
                ", applicantLegalCountry=" + applicantLegalCountry +
                ", beneficiaryCountry='" + beneficiaryCountry + '\'' +
                ", deliveryMode=" + deliveryMode +
                ", relationship='" + relationship + '\'' +
                ", currencyId=" + currencyId +
                ", isComplianceApproved=" + isComplianceApproved +
                ", complianceReceiveDate=" + complianceReceiveDate +
                ", branchTransactionDate=" + branchTransactionDate +
                ", ibftBeneDocIden='" + ibftBeneDocIden + '\'' +
                ", comment='" + comment + '\'' +
                ", sourceId=" + sourceId +
                ", bnkDesc='" + bnkDesc + '\'' +
                ", onlineStat='" + onlineStat + '\'' +
                ", codeDesc='" + codeDesc + '\'' +
                ", deliveryModeDesc='" + deliveryModeDesc + '\'' +
                ", filename='" + filename + '\'' +
                ", responseDesc='" + responseDesc + '\'' +
                ", applicantPlaceOfBirth='" + applicantPlaceOfBirth + '\'' +
                ", tranType='" + tranType + '\'' +
                ", sourceName='" + sourceName + '\'' +
                ", tieUpCode='" + tieUpCode + '\'' +
                '}';
    }

    /**toString method of class variables */


    public TransactionDetailResponseDto() {
    }

}
