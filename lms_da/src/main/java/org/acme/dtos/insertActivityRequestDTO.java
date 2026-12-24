package org.acme.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class insertActivityRequestDTO {

    private Long LEAD_ID;

    private LocalDateTime ACTIVITY_DATETIME;

    private Long ACTIVITY_TYPE_ID;

    private Long NEW_STATUS_ID;

    private String ACTION_RESULT;

    private Long CLOSE_REMARK_ID;

    private String COMMENT_TEXT;

    private String REASONING;

    private String CONVERTED_ACCOUNT_NO;

    private String CONVERTED_ACCOUNT_TITLE;

    private Long NEXT_ACTION_ID;

    private LocalDateTime NEXT_FOLLOWUP_AT;

    //temporary
    private Long CREATED_BY;

    private Integer BRANCH_ID;

    

    public Long getCLOSE_REMARK_ID() {
        return CLOSE_REMARK_ID;
    }


    public void setCLOSE_REMARK_ID(Long cLOSE_REMARK_ID) {
        CLOSE_REMARK_ID = cLOSE_REMARK_ID;
    }


    public String getCOMMENT_TEXT() {
        return COMMENT_TEXT;
    }


    public void setCOMMENT_TEXT(String cOMMENT_TEXT) {
        COMMENT_TEXT = cOMMENT_TEXT;
    }


    public String getREASONING() {
        return REASONING;
    }


    public void setREASONING(String rEASONING) {
        REASONING = rEASONING;
    }


    public String getCONVERTED_ACCOUNT_NO() {
        return CONVERTED_ACCOUNT_NO;
    }


    public void setCONVERTED_ACCOUNT_NO(String cONVERTED_ACCOUNT_NO) {
        CONVERTED_ACCOUNT_NO = cONVERTED_ACCOUNT_NO;
    }


    public String getCONVERTED_ACCOUNT_TITLE() {
        return CONVERTED_ACCOUNT_TITLE;
    }


    public void setCONVERTED_ACCOUNT_TITLE(String cONVERTED_ACCOUNT_TITLE) {
        CONVERTED_ACCOUNT_TITLE = cONVERTED_ACCOUNT_TITLE;
    }


    public Long getNEXT_ACTION_ID() {
        return NEXT_ACTION_ID;
    }


    public void setNEXT_ACTION_ID(Long nEXT_ACTION_ID) {
        NEXT_ACTION_ID = nEXT_ACTION_ID;
    }


    public LocalDateTime getNEXT_FOLLOWUP_AT() {
        return NEXT_FOLLOWUP_AT;
    }


    public void setNEXT_FOLLOWUP_AT(LocalDateTime nEXT_FOLLOWUP_AT) {
        NEXT_FOLLOWUP_AT = nEXT_FOLLOWUP_AT;
    }


    public Long getCREATED_BY() {
        return CREATED_BY;
    }


    public void setCREATED_BY(Long cREATED_BY) {
        CREATED_BY = cREATED_BY;
    }


    public Long getLEAD_ID() {
        return LEAD_ID;
    }
    

    public void setLEAD_ID(Long lEAD_ID) {
        LEAD_ID = lEAD_ID;
    }

    public LocalDateTime getACTIVITY_DATETIME() {
        return ACTIVITY_DATETIME;
    }

    public void setACTIVITY_DATETIME(LocalDateTime aCTIVITY_DATETIME) {
        ACTIVITY_DATETIME = aCTIVITY_DATETIME;
    }

    public Long getACTIVITY_TYPE_ID() {
        return ACTIVITY_TYPE_ID;
    }

    public void setACTIVITY_TYPE_ID(Long aCTIVITY_TYPE_ID) {
        ACTIVITY_TYPE_ID = aCTIVITY_TYPE_ID;
    }

    public Long getNEW_STATUS_ID() {
        return NEW_STATUS_ID;
    }

    public void setNEW_STATUS_ID(Long nEW_STATUS_ID) {
        NEW_STATUS_ID = nEW_STATUS_ID;
    }


    public String getACTION_RESULT() {
        return ACTION_RESULT;
    }


    public void setACTION_RESULT(String aCTION_RESULT) {
        ACTION_RESULT = aCTION_RESULT;
    }


    public Integer getBRANCH_ID() {
        return BRANCH_ID;
    }


    public void setBRANCH_ID(Integer bRANCH_ID) {
        BRANCH_ID = bRANCH_ID;
    }


    
}
