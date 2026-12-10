package com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.employeeQueries;

import java.util.HashMap;
import java.util.Map;

import javax.enterprise.context.RequestScoped;
import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.EmployeeDetailRequestDTO;

@RequestScoped 
public class employeeQueries {
    public static Map<String, String> getEmployeeDetailsQry(EmployeeDetailRequestDTO EmployeeDetailRequestDTO) {
        Map<String,String> queryMapObj = new HashMap<>();
        String query = "SELECT\n" +
                "    e.CONTACT_NO,\n" +
                "    e.EMAIL,\n" +
                "    e.ADDRESS\n" +
                "FROM\n" +
                "    DB2ADMIN.EMPLOYEE_TL e\n" +
                "WHERE\n" +
                "    e.EMPLOYEE_ID = '"+ EmployeeDetailRequestDTO.getEmployee_id() +"';";
        queryMapObj.put("queryString",query);
        return queryMapObj;
    }
}
