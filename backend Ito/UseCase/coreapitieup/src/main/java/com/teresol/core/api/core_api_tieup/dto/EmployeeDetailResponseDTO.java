package com.teresol.core.api.core_api_tieup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.core.api.core_api_tieup.util.ResponseParam;
import com.teresol.core.api.core_api_tieup.util.Table;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class EmployeeDetailResponseDTO {
    @Table(column = "CONTACT_NO")
    @ResponseParam(name = "contact_no")
    private String contact_no;

    @Table(column = "EMAIL")
    @ResponseParam(name = "email")
    private String email;

    @Table(column = "ADDRESS")
    @ResponseParam(name = "address")
    private String address;

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setContact_no(String contact_no) {
        this.contact_no = contact_no;
    }

    public String getContact_no() {
        return contact_no;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
}
