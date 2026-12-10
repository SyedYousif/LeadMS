package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.validation.constraints.NotNull;
import javax.ws.rs.QueryParam;
import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommissionUpdateReqDTO {
//    @NotNull(message = "advanceAmount Must Not Be Null")
    @QueryParam("advanceAmount")
    private BigDecimal advanceAmount;

    @QueryParam("commission")
    private BigDecimal commission;

    @QueryParam("agentCode")
    private String agentCode;

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public BigDecimal getCommission() {
        return commission;
    }

    public void setCommission(BigDecimal commission) {
        this.commission = commission;
    }

    public BigDecimal getAdvanceAmount() {
        return advanceAmount;
    }

    public void setAdvanceAmount(BigDecimal advanceAmount) {
        this.advanceAmount = advanceAmount;
    }

    @Override
    public String toString() {
        return "CommissionUpdateReqDTO{" +
                "advanceAmount=" + advanceAmount +
                ", commission=" + commission +
                ", agentCode='" + agentCode + '\'' +
                '}';
    }
}
