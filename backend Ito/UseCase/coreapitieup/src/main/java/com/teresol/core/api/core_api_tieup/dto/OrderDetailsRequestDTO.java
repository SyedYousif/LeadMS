package com.teresol.core.api.core_api_tieup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.ws.rs.QueryParam;
import java.sql.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDetailsRequestDTO {
//    @NotNull(message = "toDate Must Not Be Null")
    @QueryParam("toDate")
    private Date toDate;

//    @NotNull(message = "fromDate Must Not Be Null")
    @QueryParam("fromDate")
    private Date fromDate;

    @QueryParam("agentCode")
    private String agentCode;

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

    @Override
    public String toString() {
        return "OrderDetailsRequestDTO{" +
                "toDate=" + toDate +
                ", fromDate=" + fromDate +
                ", agentCode=" + agentCode +
                '}';
    }
}
