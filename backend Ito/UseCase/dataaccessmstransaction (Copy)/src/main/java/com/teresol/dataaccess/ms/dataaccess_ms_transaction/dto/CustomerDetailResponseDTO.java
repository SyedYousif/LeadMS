package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class CustomerDetailResponseDTO {
    @Table(column = "ORD_NUM")
    @ResponseParam(name = "ordNum")
    private Integer ordNum;

    @Table(column = "ORD_AMOUNT")
    @ResponseParam(name = "ordAmount")
    private Integer ordAmount;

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
        return "CustomerDetailResponseDTO{" +
                "ordNum=" + ordNum +
                ", ordAmount=" + ordAmount +
                ", errorMessage='" + errorMessage + '\'' +
                ", mBoolean=" + mBoolean +
                '}';
    }
}
