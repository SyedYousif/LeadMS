package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.ws.rs.QueryParam;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class loginRequestDTO {

    @NotNull(message = "User ID must not be null")
    @QueryParam("USER_ID")
    Integer USER_ID;

    @QueryParam("BRANCH_ID")
    Integer BRANCH_ID;

    @QueryParam("PASSWORD")
    String PASSWORD;

    @QueryParam("ROLE_NAME")
    String ROLE_NAME;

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

    public String getPASSWORD() {
        return PASSWORD;
    }

    public void setPASSWORD(String PASSWORD) {
        this.PASSWORD = PASSWORD;
    }

    public String getROLE_NAME() {
        return ROLE_NAME;
    }

    public void setROLE_NAME(String ROLE_NAME) {
        this.ROLE_NAME = ROLE_NAME;
    }
}