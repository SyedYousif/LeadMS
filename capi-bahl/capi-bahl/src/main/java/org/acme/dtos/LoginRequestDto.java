package org.acme.dtos;

public class LoginRequestDto {
    String loginId;
    String branchCode;
    String password;

    public LoginRequestDto(String loginId, String branchCode, String password) {
        this.loginId = loginId;
        this.branchCode = branchCode;
        this.password = password;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public String getLoginId() {
        return loginId;
    }
    
    public String getPassword() {
        return password;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginRequestDto [loginId=" + loginId + ", branchCode=" + branchCode + ", password=" + password
                + ", getLoginId()=" + getLoginId() + ", getBranchCode()=" + getBranchCode() + ", getPassword()="
                + getPassword() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
                + super.toString() + "]";
    }

    
}



    