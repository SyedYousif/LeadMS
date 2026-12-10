package org.acme.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

import org.acme.util.Table;
import org.acme.util.ResponseParam;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class loginResponseDTO {
    @Table(column = "NAME")
    @ResponseParam(name = "NAME")
    private String NAME;

    //public loginResponseDTO(String NAME) {
    //    this.NAME = NAME;
    //}

    public String getNAME() {
        return NAME;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }
    
}
