package org.acme.dtos;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class viewReportRequestDTO {

    private String CUSTOMER_NAME;

    private Integer LEAD_ID;

    private String CNIC;

    private Integer STATUS_ID;

    private String CONTACT_NO;
    

    private String BRANCH_CODE;

    private Long LEAD_AVENUE_ID;

    private Integer IS_SUBMITTED;

    


    public Integer getIS_SUBMITTED() {
        return IS_SUBMITTED;
    }

    public void setIS_SUBMITTED(Integer iS_SUBMITTED) {
        IS_SUBMITTED = iS_SUBMITTED;
    }

    public String getCUSTOMER_NAME() {
        return CUSTOMER_NAME;
    }

    public void setCUSTOMER_NAME(String cUSTOMER_NAME) {
        CUSTOMER_NAME = cUSTOMER_NAME;
    }

    public Integer getLEAD_ID() {
        return LEAD_ID;
    }

    public void setLEAD_ID(Integer lEAD_ID) {
        LEAD_ID = lEAD_ID;
    }

    public String getCNIC() {
        return CNIC;
    }

    public void setCNIC(String cNIC) {
        CNIC = cNIC;
    }

    public Integer getSTATUS_ID() {
        return STATUS_ID;
    }

    public void setSTATUS_ID(Integer sTATUS_ID) {
        STATUS_ID = sTATUS_ID;
    }

    public String getCONTACT_NO() {
        return CONTACT_NO;
    }

    public void setCONTACT_NO(String cONTACT_NO) {
        CONTACT_NO = cONTACT_NO;
    }

    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }

    public void setBRANCH_CODE(String bRANCH_CODE) {
        BRANCH_CODE = bRANCH_CODE;
    }

    public Long getLEAD_AVENUE_ID() {
        return LEAD_AVENUE_ID;
    }

    public void setLEAD_AVENUE_ID(Long lEAD_AVENUE_ID) {
        LEAD_AVENUE_ID = lEAD_AVENUE_ID;
    }

    public LocalDate getDateFrom() {
        return DateFrom;
    }

    public void setDateFrom(LocalDate dateFrom) {
        DateFrom = dateFrom;
    }

    public LocalDate getDateTo() {
        return DateTo;
    }

    public void setDateTo(LocalDate dateTo) {
        DateTo = dateTo;
    }

    private LocalDate DateFrom;

    private LocalDate DateTo;
    
}
