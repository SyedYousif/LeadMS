package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class empdetresDTO {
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
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
}
