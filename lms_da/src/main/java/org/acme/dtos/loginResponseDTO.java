package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

import org.acme.util.ResponseParam;
import org.acme.util.Table;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class loginResponseDTO {

    @Table(column = "USER_ID")
    @ResponseParam (name = "USER_ID")
    private Integer USER_ID;

    @Table(column = "BRANCH_CODE")
    @ResponseParam(name = "BRANCH_CODE")
    private String BRANCH_CODE;

    @Table(column = "BRANCH_ID")
    @ResponseParam (name = "BRANCH_ID")
    private Integer BRANCH_ID;

    @Table(column = "NAME")
    @ResponseParam (name = "NAME")
    private String NAME;

    @Table(column = "ROLE_NAME")
    @ResponseParam (name = "ROLE_NAME")
    private String ROLE_NAME;

    public Integer getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(Integer USER_ID) {
        this.USER_ID = USER_ID;
    }

    public Integer getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(Integer BRANCH_ID) {
        this.BRANCH_ID = BRANCH_ID;
    }

    public String getNAME() {
        return NAME;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getROLE_NAME() {
        return ROLE_NAME;
    }

    public void setROLE_NAME(String ROLE_NAME) {
        this.ROLE_NAME = ROLE_NAME;
    }
    
    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }
    
    public void setBRANCH_CODE(String BRANCH_CODE) {
        this.BRANCH_CODE = BRANCH_CODE;
    }
}