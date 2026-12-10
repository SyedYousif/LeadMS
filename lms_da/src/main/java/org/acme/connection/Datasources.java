package org.acme.connection;

import java.sql.Connection;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import io.agroal.api.AgroalDataSource;
import io.quarkus.agroal.DataSource;
import org.jboss.logging.Logger;

@ApplicationScoped
public class Datasources {

    private static final Logger logger = Logger.getLogger(Datasources.class);

    @Inject
    @DataSource("tieupds")
    AgroalDataSource tieUpAgentDetailDataSource;
    public Connection getTieUpConnection() throws Exception{
        return tieUpAgentDetailDataSource.getConnection();
    }
}
