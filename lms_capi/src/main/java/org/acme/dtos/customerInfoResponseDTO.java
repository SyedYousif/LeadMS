package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

import org.acme.util.ResponseParam;
import org.acme.util.Table;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class customerInfoResponseDTO {
    @Table(column = "LEAD_AVENUE_ID")
    @ResponseParam (name = "LEAD_AVENUE_ID")
    private Integer LEAD_AVENUE_ID;

    @Table(column = "REPORT_ID")
    @ResponseParam(name = "REPORT_ID")
    private String REPORT_ID;

    @Table(column = "LEAD_ID")
    @ResponseParam (name = "LEAD_ID")
    private Integer LEAD_ID;

    public Integer getLEAD_AVENUE_ID() {
        return LEAD_AVENUE_ID;
    }

    public void setLEAD_AVENUE_ID(Integer lEAD_AVENUE_ID) {
        LEAD_AVENUE_ID = lEAD_AVENUE_ID;
    }

    public String getREPORT_ID() {
        return REPORT_ID;
    }

    public void setREPORT_ID(String rEPORT_ID) {
        REPORT_ID = rEPORT_ID;
    }

    public Integer getLEAD_ID() {
        return LEAD_ID;
    }

    public void setLEAD_ID(Integer lEAD_ID) {
        LEAD_ID = lEAD_ID;
    }

    
}
