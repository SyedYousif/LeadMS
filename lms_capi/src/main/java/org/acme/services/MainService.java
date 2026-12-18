package org.acme.services;

/** Transaction Core API Webclients
    * DataaccessapiTransaction:                        DataaccessapiTransaction is the interface which is used to connect the Transaction Core API with Transaction DataAccess Microservice.
    * DataaccessTransactionStatusDetail:               DataaccessTransactionStatusDetail is the interface which is used to connect the Transaction Status Detail Core API with Transaction Status Detail DataAccess Microservice.
 */

import org.acme.dtos.*;
import org.acme.webClient.*;


/**
 * All the built-in classes imports :
 *
 * rest.client.inject.RestClient:        RestClient is used to initiate  DataAccessTransactionStatusDetail, DataAccessApiTransaction as Rest Clients.
 * enterprise.context.RequestScoped:     Define the scope of the classes instance in the project. (class instance will be destroyed and leave the memory when the request is completed.)
 * javax.inject.Inject:                  Inject is used to inject DataAccessTransactionStatusDetail and DataAccessApiTransaction classes to perform the functionality of these classes.
 * java.util.List                        List of Dtos is returned so List is imported.
 */

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
//import jakarta.validation.Valid;
//import java.util.ArrayList;
import java.util.List;

@RequestScoped
public class MainService {

    @Inject
    @RestClient
    da_api dataaccessApi;

    @Inject 
    Logger logger;


    public List<loginResponseDTO> getLoginDetail(loginRequestDTO loginRequestDTO) {
        return dataaccessApi.fetchloginInformation(loginRequestDTO);
    }

    public branchUserDashboardResponseDTO getBranchUserDashboard(branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
        logger.info("Inside getBranchUserDashboard method of MainService class");
        return dataaccessApi.fetchbranchUserDashboardInformation(branchUserDashboardRequestDTO);
    }

    public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {
        logger.info("Inside getHelpDeskDashboard method of MainService class");
        return dataaccessApi.fetchhelpDeskDashboardInformation();
    }

     public tools.jackson.databind.JsonNode getCustomerInformation(String action,tools.jackson.databind.JsonNode requestBody) {
        logger.info("Inside getCustomerInformation method of MainService class");
        return dataaccessApi.fetchcustomerInformation(action, requestBody);
    }

    public tools.jackson.databind.JsonNode getActivityInformation(String action,tools.jackson.databind.JsonNode requestBody) {
        logger.info("Inside getActivityInformation method of MainService class");
        return dataaccessApi.fetchactivityInformation(action, requestBody);
    }


     public tools.jackson.databind.JsonNode getViewReportInformation(
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getViewReportInformation method of MainService class");

    return dataaccessApi.fetchViewReport(requestBody);
}

public AuthenticatedUserDTO getAuthenticatedUser(String keycloakUserId) {
    return dataaccessApi.fetchAuthenticatedUser(keycloakUserId);
}
}
