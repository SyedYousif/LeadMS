package org.acme.dtos;

public class ApiResponse {
    Object data;
    String message;
    boolean success = true;
    public ApiResponse(Object data, String message, boolean success) {
        this.data = data;
        this.message = message;
        this.success = success;
    }
    public Object getData() {
        return data;
    }
    public String getMessage() {
        return message;
    }
    public boolean isSuccess() {
        return success;
    }
    public void setData(Object data) {
        this.data = data;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    @Override
    public String toString() {
        return "ApiResponse [data=" + data + ", message=" + message + ", success=" + success + ", getData()="
                + getData() + ", getMessage()=" + getMessage() + ", isSuccess()=" + isSuccess() + ", getClass()="
                + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

    
} 