package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.ws.rs.QueryParam;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class searchActivityRequestDTO {
    private Long LEAD_AVENUE_ID;

    private Integer ASSIGN_STATUS_ID;

    private String CUSTOMER_NAME;

    private String BRANCH_CODE;

    private Integer BRANCH_ID;

public Integer getBRANCH_ID() {
    return BRANCH_ID;
}

public void setBRANCH_ID(Integer BRANCH_ID) {
    this.BRANCH_ID = BRANCH_ID;
}
    public Long getLEAD_AVENUE_ID() {
        return LEAD_AVENUE_ID;
    }

    public void setLEAD_AVENUE_ID(Long lEAD_AVENUE_ID) {
        LEAD_AVENUE_ID = lEAD_AVENUE_ID;
    }

    public Integer getASSIGN_STATUS_ID() {
        return ASSIGN_STATUS_ID;
    }

    public void setASSIGN_STATUS_ID(Integer aSSIGN_STATUS_ID) {
        ASSIGN_STATUS_ID = aSSIGN_STATUS_ID;
    }

    public String getCUSTOMER_NAME() {
        return CUSTOMER_NAME;
    }

    public void setCUSTOMER_NAME(String cUSTOMER_NAME) {
        CUSTOMER_NAME = cUSTOMER_NAME;
    }

    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }

    public void setBRANCH_CODE(String bRANCH_CODE) {
        BRANCH_CODE = bRANCH_CODE;
    }

    
}
