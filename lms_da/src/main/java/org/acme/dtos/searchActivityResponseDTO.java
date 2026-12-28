package org.acme.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.acme.util.ResponseParam;
import org.acme.util.Table;

import com.fasterxml.jackson.annotation.JsonInclude;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class searchActivityResponseDTO {
    @Table(column = "CREATED_AT")
    @ResponseParam (name = "CREATED_AT")
    private LocalDate CREATED_AT;


    @Table(column = "LEAD_AVENUE")
    @ResponseParam (name = "LEAD_AVENUE")
    private String LEAD_AVENUE;
    
    @Table(column = "ASSIGN_STATUS")
    @ResponseParam (name = "ASSIGN_STATUS")
    private String ASSIGN_STATUS;

    @Table(column = "CUSTOMER_NAME")
    @ResponseParam (name = "CUSTOMER_NAME")
    private String CUSTOMER_NAME;

    @Table(column = "BRANCH_NAME")
    @ResponseParam (name = "BRANCH_NAME")
    private String BRANCH_NAME;

    @Table(column = "REMARKS")
    @ResponseParam (name = "REMARKS")
    private String REMARKS;

    @Table(column = "LEAD_ID")
    @ResponseParam (name = "LEAD_ID")
    private Long LEAD_ID;

    private String ACCOUNT_NUMBER;

    private String ACCOUNT_TITLE;

    private String CURRENT_CITY;

    private String EMAIL;

    private String CURRENT_ADDRESS;

    private String CONTACT_NO;

    private String BUSINESS_TYPE;

    private String INDUSTRY_SECTOR;

    private String CUSTOMER_CATEGORY;

    private String VISIT_PURPOSE;

    private String PERSONS_VISITING;

    private String BANKING_WITH;

    private String OTHER_BANKS_FACILITIES;

    private String CUSTOMER_CLASSIFICATION;

    private String NEXT_VISIT_DEPT;

    private String NEXT_VISIT_OFFICIALS;

    private String PREMISES_ADDRESS;

    private String KEY_SUPPLIER;

    private String KEY_BUYER;

    private LocalDateTime VISIT_DATETIME;
    
    private String KEY_PERSONS_MET;

private String VISIT_SUMMARY;

private String REFERRAL_NAME;

private String REFERRAL_NUMBER;

private String CUSTOMER_TYPE;

private LocalDateTime NEXT_FOLLOWUP_AT;



    public String getACCOUNT_NUMBER() {
        return ACCOUNT_NUMBER;
    }

    public String getKEY_PERSONS_MET() {
        return KEY_PERSONS_MET;
    }

    public void setKEY_PERSONS_MET(String kEY_PERSONS_MET) {
        KEY_PERSONS_MET = kEY_PERSONS_MET;
    }

    public String getVISIT_SUMMARY() {
        return VISIT_SUMMARY;
    }

    public void setVISIT_SUMMARY(String vISIT_SUMMARY) {
        VISIT_SUMMARY = vISIT_SUMMARY;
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

    public String getCUSTOMER_TYPE() {
        return CUSTOMER_TYPE;
    }

    public void setCUSTOMER_TYPE(String cUSTOMER_TYPE) {
        CUSTOMER_TYPE = cUSTOMER_TYPE;
    }

    public LocalDateTime getNEXT_FOLLOWUP_AT() {
        return NEXT_FOLLOWUP_AT;
    }

    public void setNEXT_FOLLOWUP_AT(LocalDateTime nEXT_FOLLOWUP_AT) {
        NEXT_FOLLOWUP_AT = nEXT_FOLLOWUP_AT;
    }

    public void setACCOUNT_NUMBER(String aCCOUNT_NUMBER) {
        ACCOUNT_NUMBER = aCCOUNT_NUMBER;
    }

    public String getACCOUNT_TITLE() {
        return ACCOUNT_TITLE;
    }

    public void setACCOUNT_TITLE(String aCCOUNT_TITLE) {
        ACCOUNT_TITLE = aCCOUNT_TITLE;
    }

    public String getCURRENT_CITY() {
        return CURRENT_CITY;
    }

    public void setCURRENT_CITY(String cURRENT_CITY) {
        CURRENT_CITY = cURRENT_CITY;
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

    public String getCONTACT_NO() {
        return CONTACT_NO;
    }

    public void setCONTACT_NO(String cONTACT_NO) {
        CONTACT_NO = cONTACT_NO;
    }

    public String getBUSINESS_TYPE() {
        return BUSINESS_TYPE;
    }

    public void setBUSINESS_TYPE(String bUSINESS_TYPE) {
        BUSINESS_TYPE = bUSINESS_TYPE;
    }

    public String getINDUSTRY_SECTOR() {
        return INDUSTRY_SECTOR;
    }

    public void setINDUSTRY_SECTOR(String iNDUSTRY_SECTOR) {
        INDUSTRY_SECTOR = iNDUSTRY_SECTOR;
    }

    public String getCUSTOMER_CATEGORY() {
        return CUSTOMER_CATEGORY;
    }

    public void setCUSTOMER_CATEGORY(String cUSTOMER_CATEGORY) {
        CUSTOMER_CATEGORY = cUSTOMER_CATEGORY;
    }

    public String getVISIT_PURPOSE() {
        return VISIT_PURPOSE;
    }

    public void setVISIT_PURPOSE(String vISIT_PURPOSE) {
        VISIT_PURPOSE = vISIT_PURPOSE;
    }

    public String getPERSONS_VISITING() {
        return PERSONS_VISITING;
    }

    public void setPERSONS_VISITING(String pERSONS_VISITING) {
        PERSONS_VISITING = pERSONS_VISITING;
    }

    public String getBANKING_WITH() {
        return BANKING_WITH;
    }

    public void setBANKING_WITH(String bANKING_WITH) {
        BANKING_WITH = bANKING_WITH;
    }

    public String getOTHER_BANKS_FACILITIES() {
        return OTHER_BANKS_FACILITIES;
    }

    public void setOTHER_BANKS_FACILITIES(String oTHER_BANKS_FACILITIES) {
        OTHER_BANKS_FACILITIES = oTHER_BANKS_FACILITIES;
    }

    public String getCUSTOMER_CLASSIFICATION() {
        return CUSTOMER_CLASSIFICATION;
    }

    public void setCUSTOMER_CLASSIFICATION(String cUSTOMER_CLASSIFICATION) {
        CUSTOMER_CLASSIFICATION = cUSTOMER_CLASSIFICATION;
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

    public String getPREMISES_ADDRESS() {
        return PREMISES_ADDRESS;
    }

    public void setPREMISES_ADDRESS(String pREMISES_ADDRESS) {
        PREMISES_ADDRESS = pREMISES_ADDRESS;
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

    public LocalDateTime getVISIT_DATETIME() {
        return VISIT_DATETIME;
    }

    public void setVISIT_DATETIME(LocalDateTime vISIT_DATETIME) {
        VISIT_DATETIME = vISIT_DATETIME;
    }

    public LocalDate getCREATED_AT() {
        return CREATED_AT;
    }

    public void setCREATED_AT(LocalDate cREATED_AT) {
        CREATED_AT = cREATED_AT;
    }

    public String getLEAD_AVENUE() {
        return LEAD_AVENUE;
    }

    public void setLEAD_AVENUE(String lEAD_AVENUE) {
        LEAD_AVENUE = lEAD_AVENUE;
    }

    public String getASSIGN_STATUS() {
        return ASSIGN_STATUS;
    }

    public void setASSIGN_STATUS(String aSSIGN_STATUS) {
        ASSIGN_STATUS = aSSIGN_STATUS;
    }

    public String getCUSTOMER_NAME() {
        return CUSTOMER_NAME;
    }

    public void setCUSTOMER_NAME(String cUSTOMER_NAME) {
        CUSTOMER_NAME = cUSTOMER_NAME;
    }

    public String getBRANCH_NAME() {
        return BRANCH_NAME;
    }

    public void setBRANCH_NAME(String bRANCH_NAME) {
        BRANCH_NAME = bRANCH_NAME;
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
