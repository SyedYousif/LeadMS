package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.acme.util.ResponseParam;
import org.acme.util.Table;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class leadActivityDTO {
    @Table(column = "LEAD_ID")
    @ResponseParam (name = "LEAD_ID")
    private Integer LEAD_ID;

    @Table(column = "ACTIVITY_DATETIME")
    @ResponseParam(name = "ACTIVITY_DATETIME")
    private LocalDateTime ACTIVITY_DATETIME;

    @Table(column = "CUSTOMER_NAME")
    @ResponseParam (name = "CUSTOMER_NAME")
    private String CUSTOMER_NAME;

    @Table(column = "ACTIVITY_ID")
    @ResponseParam (name = "ACTIVITY_ID")
    private Integer ACTIVITY_ID;

    public Integer getLEAD_ID() {
        return LEAD_ID;
    }

    public void setLEAD_ID(Integer LEAD_ID) {
        this.LEAD_ID = LEAD_ID;
    }

    public LocalDateTime getACTIVITY_DATETIME() {
        return ACTIVITY_DATETIME;
    }

    public void setACTIVITY_DATETIME(LocalDateTime ACTIVITY_DATETIME) {
        this.ACTIVITY_DATETIME = ACTIVITY_DATETIME;
    }

    public String getCUSTOMER_NAME() {
        return CUSTOMER_NAME;
    }

    public void setCUSTOMER_NAME(String CUSTOMER_NAME) {
        this.CUSTOMER_NAME = CUSTOMER_NAME;
    }

    public Integer getACTIVITY_ID() {
        return ACTIVITY_ID;
    }

    public void setACTIVITY_ID(Integer ACTIVITY_ID) {
        this.ACTIVITY_ID = ACTIVITY_ID;
    }
}
