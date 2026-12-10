package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;
/**
 * import libraries:
 * jackson.annotation.JsonInclude:                      JsonInclude will exclude all the serialized data members which are null.
 * java.math.BigDecimal                                 math library used to handle data type of decimal type
 */

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;

import java.math.BigDecimal;

/**
 * TransactionDetailPostResponseDto Class mainly contains all the response properties of the Transaction Details microservice
 * Class Names: TransactionDetailPostResponseDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class TransactionDetailPostResponseDto {
    /**
     * All Data members which are part of the response of Transaction Detail Post Response
     */
    @Table(column="Response_code")
    @ResponseParam(name="response_code")
    private  BigDecimal response_code;

    @Table(column="ID")
    @ResponseParam(name="id")
    private  BigDecimal id;

    private	String errorMessage;

    private	String statusMessage;

    public String message;

    private Boolean mboolean;

//    @Table(column = "S_NO")
//    @ResponseParam(name = "sNo")
//    private Long sNo;

    @Table(column = "TransactionId")
    @ResponseParam(name = "transactionId")
    private Long transactionId;


    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    /**
     * All Setter Getter methods of the Data Members.
     */


    public BigDecimal getResponse_code() {
        return response_code;
    }

    public void setResponse_code(BigDecimal response_code) {
        this.response_code = response_code;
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


//    public Long getsNo() {
//        return sNo;
//    }
//
//    public void setsNo(Long sNo) {
//        this.sNo = sNo;
//    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    /**
     * toString method of class variables
     */
    @Override
    public String toString() {
        return "TransactionDetailPostResponseDto{" +
                "response_code=" + response_code +
                ", id=" + id +
                ", errorMessage='" + errorMessage + '\'' +
                ", statusMessage='" + statusMessage + '\'' +
                ", message='" + message + '\'' +
                ", mboolean=" + mboolean +
                ", transactionId=" + transactionId +
                '}';
    }


}
