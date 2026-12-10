package org.acme.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.sql.*;
import org.acme.connection.Datasources;
import org.acme.database.loginQueries.loginQuery;
import org.acme.dtos.loginRequestDTO;
import org.acme.dtos.loginResponseDTO;

import org.acme.util.Utility;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class MainService {
    @Inject
    Datasources datasources;

    @Inject
    Utility utilityObj;

    public List<loginResponseDTO> getLoginDetails(loginRequestDTO request) throws Exception {

    Map<String, String> queryMapObj =loginQuery.getLoginDetailQry(request);

    String query = queryMapObj.get("queryString");

    return fnExecuteQuery(query, request, loginResponseDTO.class);
}

    /**
     * fnExecuteQuery method creates the connection by calling the getConnectionByBranch method of datasource class, then create the statement and then query is executed. ResultSet is passed as a parameter to fnLoadResultSetIntoObject method to convert the Resultset into Dto.
     *
     * @param <T>
     * @param query
     * @return List of Dto which are formed by the ResultSet.
     */
    
public <T> List<T> fnExecuteQuery(String query,loginRequestDTO request,Class<T> type) throws Exception {

    List<T> listObj = new ArrayList<>();

    try (Connection connection = datasources.getTieUpConnection();
         PreparedStatement statement = connection.prepareStatement(query)) {

        // Numeric parameters
        statement.setInt(1, request.getUSER_ID());
        statement.setInt(2, request.getBRANCH_ID());

        // String parameters
        statement.setString(3, request.getPASSWORD());
        statement.setString(4, request.getROLE_NAME());

        try (ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                T t = type.getDeclaredConstructor().newInstance();

                utilityObj.loadResultSetIntoObject(rs, t);

                listObj.add(t);
            }
        }
    }

    return listObj;
}
}
