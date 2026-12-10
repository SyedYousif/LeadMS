package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import javax.ws.rs.QueryParam;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDetailRequestDTO {
    @QueryParam("employee_id")
    private Integer employee_id;

    public int getEmployee_id(){
        return employee_id;
    }

    public void setEmployee_id(int employee_id){
        this.employee_id = employee_id;
    }

    public String toString(){
        return "EmployeeDetailRequestDTO{" + "employee_id" + employee_id + '}';
    }
}
