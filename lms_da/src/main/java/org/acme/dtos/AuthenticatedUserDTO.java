package org.acme.dtos;

public class AuthenticatedUserDTO {

    private Integer USER_ID;
    private Integer ROLE_ID;
    private Integer BRANCH_ID;
    private String NAME;
    private String BRANCH_CODE;

    public String getBRANCH_CODE() {
    return BRANCH_CODE;
    }

    public void setBRANCH_CODE(String BRANCH_CODE) {
    this.BRANCH_CODE = BRANCH_CODE;
    }

    public Integer getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(Integer USER_ID) {
        this.USER_ID = USER_ID;
    }

    public Integer getROLE_ID() {
        return ROLE_ID;
    }

    public void setROLE_ID(Integer ROLE_ID) {
        this.ROLE_ID = ROLE_ID;
    }

    public Integer getBRANCH_ID() {
        return BRANCH_ID;
    }

    public void setBRANCH_ID(Integer BRANCH_ID) {
        this.BRANCH_ID = BRANCH_ID;
    }

    public String getNAME() {
        return NAME;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }
}