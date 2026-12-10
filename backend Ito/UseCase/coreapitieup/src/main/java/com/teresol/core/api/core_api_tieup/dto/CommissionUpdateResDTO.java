package com.teresol.core.api.core_api_tieup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.core.api.core_api_tieup.util.ResponseParam;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class CommissionUpdateResDTO {
    @ResponseParam(name = "errorMessage")
    private String errorMessage;
    @ResponseParam(name = "message")
    private String message;
    @ResponseParam(name = "mBoolean")
    private boolean mBoolean;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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
        return "CommissionUpdateResDTO{" +
                "errorMessage='" + errorMessage + '\'' +
                ", message='" + message + '\'' +
                ", mBoolean=" + mBoolean +
                '}';
    }
}
