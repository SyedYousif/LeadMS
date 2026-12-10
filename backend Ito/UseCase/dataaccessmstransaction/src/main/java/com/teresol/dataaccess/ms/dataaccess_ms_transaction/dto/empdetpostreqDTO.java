package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;
/**
 * import libraries:
 * javax.ws.rs.QueryParam:                          Defines that Request is passed as query params.
 * jackson.annotation.JsonInclude:               JsonInclude will exclude all the serialized data members which are null.
 * javax.validation.constraints.NotNull:             Validates that the particular data member should not be Null.
 * javax.validation.constraints.NotBlank;            Validates that the particular data member should not be Blank.
 * java.math.BigDecimal                                 math library used to handle data type of decimal type
 * java.sql.Timestamp;                               Datatype which is used to get value from database which are stored as DateTime
 */

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.validation.constraints.NotNull;
import javax.ws.rs.QueryParam;
import java.math.BigDecimal;

/**
 * TransactionDetailPostRequestDto Class mainly contains all the request properties of the Transaction Details microservice
 * Class Names: TransactionDetailPostRequestDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class empdetpostreqDTO {

    /**
     * All Data members which are part of the request of Transaction Detail Post Request
     */
    @NotNull(message = "Employee ID must not be null")
    @QueryParam("employee_id")
    public Integer employee_id;


    @QueryParam("employee_name")
    public String employee_name;

    @QueryParam("contact_no")
    public String contact_no;

    @QueryParam("email")
    public String email;

    @QueryParam("address")
    public static String address;

    public static String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact_no() {
        return contact_no;
    }

    public void setContact_no(String contact_no) {
        this.contact_no = contact_no;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(Integer employee_id) {
        this.employee_id = employee_id;
    }

    public String getEmployee_name() {
        return employee_name;
    }

    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }
}