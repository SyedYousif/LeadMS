package org.acme;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import org.acme.util.Utility;
import org.jboss.logging.Logger;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;

import org.acme.dtos.*;
import org.acme.services.MainService;


     

@SuppressWarnings("CallToPrintStackTrace")
@Path("/")
public class MainResource {

    private static final Logger logger = Logger.getLogger(MainResource.class);

  @Inject
  MainService mainService;

  @Inject
  Utility utility;

  ObjectMapper objectMapper = new ObjectMapper();

  @POST
  @Path("/branch-user-dashboard")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public branchUserDashboardResponseDTO getBranchUserDashboard(@Valid branchUserDashboardRequestDTO request) throws Exception {
    logger.info("Received request for Branch User Dashboard");

try {
    branchUserDashboardResponseDTO response =
            mainService.getBranchUserDashboard(request);

    logger.info("Branch User Dashboard request completed successfully");

    return response;

} catch (Exception e) {
    logger.errorf(
            "Branch User Dashboard request failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}
  }

@GET
@Path("/helpdesk-user-dashboard")
@Produces(MediaType.APPLICATION_JSON)
public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {
    logger.info("Received request for Helpdesk Dashboard");

try {
    helpDeskDashboardResponseDTO response =
            mainService.getHelpDeskDashboard();

    logger.info("Helpdesk Dashboard request completed successfully");

    return response;

} catch (Exception e) {
    logger.errorf(
            "Helpdesk Dashboard request failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}
}


@POST
@Path("/customer-information")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response customerInformation(@QueryParam("action") String action,JsonNode requestBody) throws Exception {

    logger.infof("Received Customer Information request. Action: %s", action);

    if (action == null || action.isBlank()) {
        throw new BadRequestException(
                "Please specify action=create or action=search"
        );
    }

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException("Request body is required");
    }

    try{

    switch (action.toLowerCase()) {

        case "create": {

            customerInfoRequestDTO request =objectMapper.treeToValue(requestBody,customerInfoRequestDTO.class);

            customerInfoResponseDTO response =mainService.insertCustomerInformation(request);

            logger.info("Customer Information create completed successfully");

            return Response.ok(response).build();
        }

        case "search": {

            custInfoSearchRequestDTO request =objectMapper.treeToValue(requestBody,custInfoSearchRequestDTO.class);

            List<custInfoSearchResponseDTO> response =mainService.searchCustomerInformation(request);

            logger.info("Customer Information create completed successfully");
return Response.ok(response).build();
        }

        default:
            throw new BadRequestException(
                    "Invalid action. Use create or search"
            );
    }
}catch (Exception e) {
    logger.errorf(
            "Customer Information request failed. Exception: %s",
            e.getClass().getSimpleName()
    );
    throw e;
}
}



@POST
@Path("/activity")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response activity(
        @QueryParam("action") String action,
        JsonNode requestBody) throws Exception {

            logger.infof("Received Lead Activity request. Action: %s", action);

    if (action == null || action.isBlank()) {
        throw new BadRequestException(
                "Please specify action=search or action=create"
        );
    }

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException(
                "Request body is required"
        );
    }

    try{

    switch (action.toLowerCase()) {

        case "search": {

            searchActivityRequestDTO request =
                    objectMapper.treeToValue(
                            requestBody,
                            searchActivityRequestDTO.class
                    );

            List<searchActivityResponseDTO> response =
                    mainService.searchActivityLeads(request);

            logger.info("Lead Activity search completed successfully");
return Response.ok(response).build();
        }

        case "create": {

            insertActivityRequestDTO request =
                    objectMapper.treeToValue(
                            requestBody,
                            insertActivityRequestDTO.class
                    );

            insertActivityResponseDTO response =
                    mainService.insertActivity(request);

            logger.info("Lead Activity create completed successfully");
return Response.ok(response).build();
        }

        default:
            throw new BadRequestException(
                    "Invalid action. Allowed actions: search, create"
            );
    }
}
catch (IllegalArgumentException e) {

    logger.warnf(
            "Lead Activity validation failed: %s",
            e.getMessage()
    );

    tools.jackson.databind.node.ObjectNode errorResponse =
            objectMapper.createObjectNode();

    errorResponse.put("success", false);
    errorResponse.put("message", e.getMessage());

    return Response.status(Response.Status.BAD_REQUEST)
            .entity(errorResponse)
            .build();

}
catch (Exception e) {

    logger.errorf(
            "Lead Activity request failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}
}

@POST
@Path("/view-report")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response viewReport(JsonNode requestBody) throws Exception {

    logger.info("Received View Report request");

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException(
                "View report request body is required");
    }

    viewReportRequestDTO request =
            objectMapper.treeToValue(
                    requestBody,
                    viewReportRequestDTO.class
            );

    List<viewReportResponseDTO> response =
            mainService.getViewReport(request);

    try {
    // Keep your existing service call and response handling here.

    logger.info("View Report request completed successfully");

    return Response.ok(response).build();

} catch (Exception e) {
    logger.errorf(
            "View Report request failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}
}

@GET
@Path("/authenticated-user")
@Produces(MediaType.APPLICATION_JSON)
public AuthenticatedUserDTO getAuthenticatedUser(
        @QueryParam("keycloakUserId") String keycloakUserId)
        throws Exception {

    logger.info("Received Authenticated User Details request");

try {
    AuthenticatedUserDTO response =
            mainService.getAuthenticatedUser(keycloakUserId);

    if (response == null) {
        logger.warn("No DB2 user record found for authenticated user");
    } else {
        logger.info("Authenticated User Details request completed successfully");
    }

    return response;

} catch (Exception e) {
    logger.errorf(
            "Authenticated User Details request failed. Exception: %s",
            e.getClass().getSimpleName()
    );

    throw e;
}
}
@GET
@Path("/account/{accountNumber}")
@Produces(MediaType.APPLICATION_JSON)
public Response getAccountByNumber(
        @PathParam("accountNumber") String accountNumber,
        @QueryParam("leadId") Long leadId) {

    logger.info("Received Account Lookup request");

    try {
        if (accountNumber == null || accountNumber.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of(
                            "success", false,
                            "message", "Account number is required."
                    ))
                    .build();
        }

        var account = mainService.getAccountByNumber(
                accountNumber.trim(), leadId);

        if (account == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of(
                            "success", false,
                            "message", "Account number does not exist."
                    ))
                    .build();
        }

        return Response.ok(account).build();

    } catch (IllegalArgumentException e) {

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(Map.of(
                        "success", false,
                        "message", e.getMessage()
                ))
                .build();

    } catch (Exception e) {

        logger.error("Account lookup failed", e);

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(Map.of(
                        "success", false,
                        "message", "Unable to retrieve account details."
                ))
                .build();
    }
}

@GET
@Path("/branches")
@Produces(MediaType.APPLICATION_JSON)
public List<branchDTO> getAllBranches() throws Exception {

    logger.info("Received request to fetch branches");

    return mainService.getAllBranches();
}


}