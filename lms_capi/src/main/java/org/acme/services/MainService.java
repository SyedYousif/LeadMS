package org.acme.services;

import org.acme.dtos.*;
import org.acme.webClient.*;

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

    public branchUserDashboardResponseDTO getBranchUserDashboard(
        branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {

    logger.info("Starting DA call for Branch User Dashboard");

    try {
        branchUserDashboardResponseDTO response =
                dataaccessApi.fetchbranchUserDashboardInformation(
                        branchUserDashboardRequestDTO);

        logger.info("DA call successful for Branch User Dashboard");

        return response;

    } catch (Exception e) {
        logger.errorf(
                "DA call failed for Branch User Dashboard. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

    public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {

    logger.info("Starting DA call for Helpdesk Dashboard");

    try {
        helpDeskDashboardResponseDTO response =
                dataaccessApi.fetchhelpDeskDashboardInformation();

        logger.info("DA call successful for Helpdesk Dashboard");

        return response;

    } catch (Exception e) {
        logger.errorf(
                "DA call failed for Helpdesk Dashboard. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

    public tools.jackson.databind.JsonNode getCustomerInformation(
        String action,
        tools.jackson.databind.JsonNode requestBody) {

    logger.infof("Starting DA call for Customer Information. Action: %s", action);

    try {
        tools.jackson.databind.JsonNode response =
                dataaccessApi.fetchcustomerInformation(action, requestBody);

        logger.infof("DA call successful for Customer Information. Action: %s", action);

        return response;

    } catch (RuntimeException e) {
        logger.errorf(
                "DA call failed for Customer Information. Action: %s. Exception: %s",
                action,
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

    public tools.jackson.databind.JsonNode getActivityInformation(
        String action,
        tools.jackson.databind.JsonNode requestBody) {

    logger.infof("Starting DA call for Lead Activity. Action: %s", action);

    try {
        tools.jackson.databind.JsonNode response =
                dataaccessApi.fetchactivityInformation(action, requestBody);

        logger.infof("DA call successful for Lead Activity. Action: %s", action);

        return response;

    } catch (RuntimeException e) {
        logger.errorf(
                "DA call failed for Lead Activity. Action: %s. Exception: %s",
                action,
                e.getClass().getSimpleName()
        );

        throw e;
    }
}


    public tools.jackson.databind.JsonNode getViewReportInformation(
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Starting DA call for View Report");

    try {
        tools.jackson.databind.JsonNode response =
                dataaccessApi.fetchViewReport(requestBody);

        logger.info("DA call successful for View Report");

        return response;

    } catch (RuntimeException e) {
        logger.errorf(
                "DA call failed for View Report. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

public AuthenticatedUserDTO getAuthenticatedUser(String keycloakUserId) {

    logger.info("Starting DA call for Authenticated User Details");

    try {
        AuthenticatedUserDTO response =
                dataaccessApi.fetchAuthenticatedUser(keycloakUserId);

        if (response == null) {
            logger.warn("DA returned no user record for authenticated user");
        } else {
            logger.info("DA call successful for Authenticated User Details");
        }

        return response;

    } catch (RuntimeException e) {
        logger.errorf(
                "DA call failed for Authenticated User Details. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

public tools.jackson.databind.JsonNode getAccountByNumber(
        String accountNumber, Long LeadId) {

    logger.info("Starting DA call for Account Lookup");

    try {
        tools.jackson.databind.JsonNode response =
                dataaccessApi.fetchAccountByNumber(accountNumber, LeadId);

        logger.info("DA call successful for Account Lookup");

        return response;

    } catch (RuntimeException e) {
        logger.errorf(
                "DA call failed for Account Lookup. Exception: %s",
                e.getClass().getSimpleName()
        );

        throw e;
    }
}

public List<branchDTO> getAllBranches() {

    logger.info("Fetching branches from DA");

    return dataaccessApi.fetchAllBranches();
}
}
