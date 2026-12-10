package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.ws.rs.QueryParam;
import java.sql.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerDetailRequestDTO {

    @QueryParam("toDate")
    private Date toDate;

    //    @NotNull(message = "fromDate Must Not Be Null")
    @QueryParam("fromDate")
    private Date fromDate;

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    @Override
    public String toString() {
        return "CustomerDetailRequestDTO{" +
                "toDate=" + toDate +
                ", fromDate=" + fromDate +
                '}';
    }
}
