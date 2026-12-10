package com.teresol.dataaccess.ms.dataaccess_ms_transaction.connection;

import io.agroal.api.AgroalDataSource;
import io.quarkus.agroal.DataSource;
import io.quarkus.arc.Unremovable;
import io.quarkus.credentials.CredentialsProvider;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
@Unremovable
@Named("ccard-credential-provider")
public class CCardCredentialsProvider implements CredentialsProvider {

    @Inject
    @DataSource("ccard-app")
    AgroalDataSource cCardDataSource;

    @Override
    public Map<String, String> getCredentials(String credentialsProviderName) {
        String username = "";
        String password = "";
        try (Connection connection = cCardDataSource.getConnection();
                PreparedStatement preparedStatement = connection
                        .prepareStatement("SELECT * FROM APPUSER.CONNECTION_TL ct2 ");
                ResultSet resultSet = preparedStatement.executeQuery();) {

            if (resultSet.next()) {
                username = resultSet.getString("USER_ID");
                password = resultSet.getString("PASSWORD");
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        Map<String, String> properties = new HashMap<>();
        properties.put(USER_PROPERTY_NAME, username);
        properties.put(PASSWORD_PROPERTY_NAME, PasswordDecrypter.getDecryptPsw(username,
                password).toLowerCase());
        return properties;
    }

}
