package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;
/**
 * import libraries:
 * jackson.annotation.JsonInclude:                      JsonInclude will exclude all the serialized data members which are null.
 * java.math.BigDecimal                                 math library used to handle data type of decimal type
 */

import com.fasterxml.jackson.annotation.JsonInclude;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.ResponseParam;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.util.Table;

import java.math.BigDecimal;

/**
 * TransactionDetailPostResponseDto Class mainly contains all the response properties of the Transaction Details microservice
 * Class Names: TransactionDetailPostResponseDto.java
 * @version 1.0
 * @brief Contains all response params for Transaction Details dataaccess microservice
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class empdetpostresDTO {
    /**
     * All Data members which are part of the response of Transaction Detail Post Response
     */
    @Table(column="EMPLOYEE_ID")
    @ResponseParam(name="employee_id")
    private  Integer employee_id;

    public Integer getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(Integer employee_id) {
        this.employee_id = employee_id;
    }

}
