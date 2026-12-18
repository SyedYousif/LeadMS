package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.ws.rs.QueryParam;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class loginRequestDTO {

    @NotNull(message = "User Name must not be null")
    String USER_NAME;
    
    String BRANCH_CODE;

    @NotNull(message = "Password must not be null")
    String PASSWORD;
 
    @NotNull(message = "Role ID must not be null")
    Integer ROLE_ID;


    public String getPASSWORD() {
        return PASSWORD;
    }

    public String getUSER_NAME() {
        return USER_NAME;
    }

    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }

    public void setUSER_NAME(String uSER_NAME) {
        USER_NAME = uSER_NAME;
    }

    public void setBRANCH_CODE(String bRANCH_CODE) {
        BRANCH_CODE = bRANCH_CODE;
    }

    public Integer getROLE_ID() {
        return ROLE_ID;
    }

    public void setROLE_ID(Integer rOLE_ID) {
        ROLE_ID = rOLE_ID;
    }

    public void setPASSWORD(String PASSWORD) {
        this.PASSWORD = PASSWORD;
    }

}