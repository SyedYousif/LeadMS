package org.acme.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.acme.database.Datasources;
import org.acme.dtos.LoginRequestDto;
import org.acme.dtos.UserInfoDto;
import org.jboss.logging.Logger;

@ApplicationScoped
public class MainService {

    @Inject
    Datasources datasource;

    @Inject
    Logger logger;

    public UserInfoDto getUser(LoginRequestDto dto) {
        try (Connection connection = datasource.getConnection()) {
            String sqlQuery = "SELECT LOGIN_ID, ROLE_ID, VARCHAR_FORMAT(LASTLOGGEDIN, 'DD/MM/YYYY') AS LASTLOGGEDIN, VARCHAR_FORMAT(DATE(CURRENT_TIMESTAMP), 'DD/MM/YYYY') AS CURRENTDATE, LPAD(BRANCH_CD, 4, '0') AS BRANCH_CD FROM USER_TL WHERE LOGIN_ID = ? AND BRANCH_CD = ? AND PASSWORD = ? ";
            try (
                    PreparedStatement preparedStatement = connection
                            .prepareStatement(sqlQuery)) {

                preparedStatement.setString(1, dto.getLoginId());
                preparedStatement.setString(2, dto.getBranchCode());
                preparedStatement.setString(3, dto.getPassword());
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        UserInfoDto user = new UserInfoDto(
                                resultSet.getString("LOGIN_ID"),
                                resultSet.getString("BRANCH_CD"),
                                resultSet.getInt("ROLE_ID"),
                                resultSet.getString("LASTLOGGEDIN"),
                                resultSet.getString("CURRENTDATE"));

                        // String updateQuery = "UPDATE USER_TL SET lastLoggedIn = CURRENT_TIMESTAMP
                        // WHERE login_id = ?";
                        // try (PreparedStatement updateStmt = connection.prepareStatement(updateQuery))
                        // {
                        // updateStmt.setString(1, dto.getLoginId());
                        // updateStmt.executeUpdate();
                        // }

                        return user;
                    }
                }
            }

        } catch (Exception e) {
            logger.error("Unexpected error occurred while retrieving user with loginId " + dto.toString(), e);
        }
        return null;
    }

}