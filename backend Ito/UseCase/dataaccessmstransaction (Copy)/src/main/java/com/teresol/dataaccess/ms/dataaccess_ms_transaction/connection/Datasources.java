package com.teresol.dataaccess.ms.dataaccess_ms_transaction.connection;


import java.sql.Connection;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import io.agroal.api.AgroalDataSource;
import io.quarkus.agroal.DataSource;
import org.jboss.logging.Logger;

@ApplicationScoped
public class Datasources {


    @Inject
    @DataSource("cpu")
    AgroalDataSource cpuDataSource;

    @Inject
    @DataSource("karachi-main")
    AgroalDataSource karachiMainDataSource;

    @Inject
    @DataSource("conventional")
    AgroalDataSource conventionalDataSource;

    @Inject
    @DataSource("islamic")
    AgroalDataSource islamicDataSource;

    @Inject
    @DataSource("po")
    AgroalDataSource poDatasource;


    @Inject
    Logger log;

    @Inject
    @DataSource("tieupds")
    AgroalDataSource tieUpAgentDetailDataSource;

    public Connection getTieUpConnection() throws Exception{
        return tieUpAgentDetailDataSource.getConnection();
    }

    public Connection getConnectionByBranch(String branchCode) throws Exception{
          log.info("REQUEST BRANCH CODE "+branchCode);
        if (branchCode.equals("1001")) {
            log.info("Connection with karachi main");
            return karachiMainDataSource.getConnection();
        } else if (branchCode.equals("1999")) {
            log.info("Connection with cpuDataSource");
            return cpuDataSource.getConnection();
        } else if (branchCode.length() == 4 && branchCode.charAt(0) == '5') {
            log.info("Connection with islamic");
            return islamicDataSource.getConnection();
        } else {
            log.info("Connection with conventional");
            return conventionalDataSource.getConnection();
        }
    }

    public Connection getCPUConnection() throws Exception{
        return cpuDataSource.getConnection();
    }

    public Connection getPoConnection() throws Exception{
        return poDatasource.getConnection();
    }

//    public Connection getsqliteConnection() throws Exception{
//        return sqliteDb.getConnection();
//    }

}
