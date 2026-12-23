package org.acme.dtos;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class customerInfoRequestDTO {
    
    @NotNull(message = "Lead Avenue ID must not be null")
    private Long LEAD_AVENUE_ID;

    private Integer IS_SUBMITTED;

    private Long LEAD_ID;

    private String BRANCH_CODE;

    private String REMARKS;
    
    private String CUSTOMER_NAME;

    private String CONTACT_NO;

    private String EMAIL;

    private String CURRENT_ADDRESS;

    private String CURRENT_CITY;

    private LocalDateTime VISIT_DATETIME;

    private Integer BUSINESS_TYPE_ID;

    private Integer CUSTOMER_CATEGORY_ID;

    private Integer VISIT_PURPOSE_ID;

    private Integer PERSONS_VISITING_ID;

    private Integer CUSTOMER_TYPE_ID;

    private String BANKING_WITH;

    private String KEY_PERSONS_MET;

    private String ACCOUNT_NUMBER;

    private String OTHER_BANKS_FACILITIES;

    private String PREMISES_ADDRESS;

    private String INDUSTRY_SECTOR;

    private Integer CLASSIFICATION_ID;

    private String NEXT_VISIT_DEPT;

    private String NEXT_VISIT_OFFICIALS;

    private LocalDate NEXT_FOLLOWUP_AT;

    private String KEY_SUPPLIER;

    private String KEY_BUYER;

    private String REFERRAL_NAME;

    private String REFERRAL_NUMBER;

    private String VISIT_SUMMARY;

    private Long STATUS_ID;

    private Long ASSIGN_STATUS_ID;

    private String CNIC;
    private String ACCOUNT_TITLE;

// Temporary for backend testing.
// Later, derive this from the authenticated user.
    private Long CREATED_BY;

    
    
    

    
    public String getCNIC() {
        return CNIC;
    }

    public void setCNIC(String cNIC) {
        CNIC = cNIC;
    }

    public String getACCOUNT_TITLE() {
        return ACCOUNT_TITLE;
    }

    public void setACCOUNT_TITLE(String aCCOUNT_TITLE) {
        ACCOUNT_TITLE = aCCOUNT_TITLE;
    }

    public Long getCREATED_BY() {
        return CREATED_BY;
    }

    public void setCREATED_BY(Long cREATED_BY) {
        CREATED_BY = cREATED_BY;
    }

    public String getCUSTOMER_NAME() {
        return CUSTOMER_NAME;
    }

    public void setCUSTOMER_NAME(String cUSTOMER_NAME) {
        CUSTOMER_NAME = cUSTOMER_NAME;
    }

    public String getCONTACT_NO() {
        return CONTACT_NO;
    }

    public void setCONTACT_NO(String cONTACT_NO) {
        CONTACT_NO = cONTACT_NO;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setEMAIL(String eMAIL) {
        EMAIL = eMAIL;
    }

    public String getCURRENT_ADDRESS() {
        return CURRENT_ADDRESS;
    }

    public void setCURRENT_ADDRESS(String cURRENT_ADDRESS) {
        CURRENT_ADDRESS = cURRENT_ADDRESS;
    }

    public String getCURRENT_CITY() {
        return CURRENT_CITY;
    }

    public void setCURRENT_CITY(String cURRENT_CITY) {
        CURRENT_CITY = cURRENT_CITY;
    }

    public LocalDateTime getVISIT_DATETIME() {
        return VISIT_DATETIME;
    }

    public void setVISIT_DATETIME(LocalDateTime vISIT_DATETIME) {
        VISIT_DATETIME = vISIT_DATETIME;
    }

    public Integer getBUSINESS_TYPE_ID() {
        return BUSINESS_TYPE_ID;
    }

    public void setBUSINESS_TYPE_ID(Integer bUSINESS_TYPE_ID) {
        BUSINESS_TYPE_ID = bUSINESS_TYPE_ID;
    }

    public Integer getCUSTOMER_CATEGORY_ID() {
        return CUSTOMER_CATEGORY_ID;
    }

    public void setCUSTOMER_CATEGORY_ID(Integer cUSTOMER_CATEGORY_ID) {
        CUSTOMER_CATEGORY_ID = cUSTOMER_CATEGORY_ID;
    }

    public Integer getVISIT_PURPOSE_ID() {
        return VISIT_PURPOSE_ID;
    }

    public void setVISIT_PURPOSE_ID(Integer vISIT_PURPOSE_ID) {
        VISIT_PURPOSE_ID = vISIT_PURPOSE_ID;
    }

    public Integer getPERSONS_VISITING_ID() {
        return PERSONS_VISITING_ID;
    }

    public void setPERSONS_VISITING_ID(Integer pERSONS_VISITING_ID) {
        PERSONS_VISITING_ID = pERSONS_VISITING_ID;
    }

    public Integer getCUSTOMER_TYPE_ID() {
        return CUSTOMER_TYPE_ID;
    }

    public void setCUSTOMER_TYPE_ID(Integer cUSTOMER_TYPE_ID) {
        CUSTOMER_TYPE_ID = cUSTOMER_TYPE_ID;
    }

    public String getBANKING_WITH() {
        return BANKING_WITH;
    }

    public void setBANKING_WITH(String bANKING_WITH) {
        BANKING_WITH = bANKING_WITH;
    }

    public String getKEY_PERSONS_MET() {
        return KEY_PERSONS_MET;
    }

    public void setKEY_PERSONS_MET(String kEY_PERSONS_MET) {
        KEY_PERSONS_MET = kEY_PERSONS_MET;
    }

    public String getACCOUNT_NUMBER() {
        return ACCOUNT_NUMBER;
    }

    public void setACCOUNT_NUMBER(String aCCOUNT_NUMBER) {
        ACCOUNT_NUMBER = aCCOUNT_NUMBER;
    }

    public String getOTHER_BANKS_FACILITIES() {
        return OTHER_BANKS_FACILITIES;
    }

    public void setOTHER_BANKS_FACILITIES(String oTHER_BANKS_FACILITIES) {
        OTHER_BANKS_FACILITIES = oTHER_BANKS_FACILITIES;
    }

    public String getPREMISES_ADDRESS() {
        return PREMISES_ADDRESS;
    }

    public void setPREMISES_ADDRESS(String pREMISES_ADDRESS) {
        PREMISES_ADDRESS = pREMISES_ADDRESS;
    }

    public String getINDUSTRY_SECTOR() {
        return INDUSTRY_SECTOR;
    }

    public void setINDUSTRY_SECTOR(String iNDUSTRY_SECTOR) {
        INDUSTRY_SECTOR = iNDUSTRY_SECTOR;
    }

    public Integer getCLASSIFICATION_ID() {
        return CLASSIFICATION_ID;
    }

    public void setCLASSIFICATION_ID(Integer cLASSIFICATION_ID) {
        CLASSIFICATION_ID = cLASSIFICATION_ID;
    }

    public String getNEXT_VISIT_DEPT() {
        return NEXT_VISIT_DEPT;
    }

    public void setNEXT_VISIT_DEPT(String nEXT_VISIT_DEPT) {
        NEXT_VISIT_DEPT = nEXT_VISIT_DEPT;
    }

    public String getNEXT_VISIT_OFFICIALS() {
        return NEXT_VISIT_OFFICIALS;
    }

    public void setNEXT_VISIT_OFFICIALS(String nEXT_VISIT_OFFICIALS) {
        NEXT_VISIT_OFFICIALS = nEXT_VISIT_OFFICIALS;
    }

    public LocalDate getNEXT_FOLLOWUP_AT() {
        return NEXT_FOLLOWUP_AT;
    }

    public void setNEXT_FOLLOWUP_AT(LocalDate nEXT_FOLLOWUP_AT) {
        NEXT_FOLLOWUP_AT = nEXT_FOLLOWUP_AT;
    }

    public String getKEY_SUPPLIER() {
        return KEY_SUPPLIER;
    }

    public void setKEY_SUPPLIER(String kEY_SUPPLIER) {
        KEY_SUPPLIER = kEY_SUPPLIER;
    }

    public String getKEY_BUYER() {
        return KEY_BUYER;
    }

    public void setKEY_BUYER(String kEY_BUYER) {
        KEY_BUYER = kEY_BUYER;
    }

    public String getREFERRAL_NAME() {
        return REFERRAL_NAME;
    }

    public void setREFERRAL_NAME(String rEFERRAL_NAME) {
        REFERRAL_NAME = rEFERRAL_NAME;
    }

    public String getREFERRAL_NUMBER() {
        return REFERRAL_NUMBER;
    }

    public void setREFERRAL_NUMBER(String rEFERRAL_NUMBER) {
        REFERRAL_NUMBER = rEFERRAL_NUMBER;
    }

    public String getVISIT_SUMMARY() {
        return VISIT_SUMMARY;
    }

    public void setVISIT_SUMMARY(String vISIT_SUMMARY) {
        VISIT_SUMMARY = vISIT_SUMMARY;
    }

    public Long getLEAD_AVENUE_ID() {
        return LEAD_AVENUE_ID;
    }

    public void setLEAD_AVENUE_ID(Long LEAD_AVENUE_ID) {
        this.LEAD_AVENUE_ID = LEAD_AVENUE_ID;
    }

    public String getBRANCH_CODE() {
        return BRANCH_CODE;
    }

    public void setBRANCH_CODE(String BRANCH_CODE) {
        this.BRANCH_CODE = BRANCH_CODE;
    }

    public Long getSTATUS_ID() {
        return STATUS_ID;
    }

    public void setSTATUS_ID(Long sTATUS_ID) {
        STATUS_ID = sTATUS_ID;
    }

    public Long getASSIGN_STATUS_ID() {
        return ASSIGN_STATUS_ID;
    }

    public void setASSIGN_STATUS_ID(Long aSSIGN_STATUS_ID) {
        ASSIGN_STATUS_ID = aSSIGN_STATUS_ID;
    }

    public Integer getIS_SUBMITTED() {
        return IS_SUBMITTED;
    }

    public void setIS_SUBMITTED(Integer iS_SUBMITTED) {
        IS_SUBMITTED = iS_SUBMITTED;
    }

    public String getREMARKS() {
        return REMARKS;
    }

    public void setREMARKS(String rEMARKS) {
        REMARKS = rEMARKS;
    }

    public Long getLEAD_ID() {
        return LEAD_ID;
    }

    public void setLEAD_ID(Long lEAD_ID) {
        LEAD_ID = lEAD_ID;
    }

    
}
