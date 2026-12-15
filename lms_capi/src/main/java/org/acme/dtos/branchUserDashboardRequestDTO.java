package org.acme.dtos;

import java.time.LocalDate;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class branchUserDashboardRequestDTO {
    //@QueryParam("ACTIVITY_DATETIME")
    private LocalDate ACTIVITY_DATETIME;

    @NotNull(message = "Branch Code must not be null")
    //@QueryParam("BRANCH_CODE")
    private String BRANCH_CODE;

    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }

    public void setBRANCH_CODE(String BRANCH_CODE) {
        this.BRANCH_CODE = BRANCH_CODE;
    }

    public LocalDate getACTIVITY_DATETIME() {
        return ACTIVITY_DATETIME;
    }

    public void setACTIVITY_DATETIME(LocalDate aCTIVITY_DATETIME) {
        ACTIVITY_DATETIME = aCTIVITY_DATETIME;
    }

}