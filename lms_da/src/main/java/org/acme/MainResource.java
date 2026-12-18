package org.acme;

import java.util.ArrayList;
import java.util.List;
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

  @Inject
  MainService mainService;

  @Inject
  Utility utility;

  ObjectMapper objectMapper = new ObjectMapper();

  @POST
@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public List<loginResponseDTO> getLoginDetails(
        @Valid loginRequestDTO request) throws Exception {

    if (request == null
            || request.getUSER_NAME() == null
            || request.getUSER_NAME().isBlank()) {
        throw new BadRequestException("Username is required");
    }

    if (request.getPASSWORD() == null
            || request.getPASSWORD().isBlank()) {
        throw new BadRequestException("Password is required");
    }

    if (request.getROLE_ID() == null) {
        throw new BadRequestException("Role ID is required");
    }

    return mainService.getLoginDetails(request);
}

  @POST
  @Path("/branch-user-dashboard")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public branchUserDashboardResponseDTO getBranchUserDashboard(@Valid branchUserDashboardRequestDTO request) throws Exception {
    return mainService.getBranchUserDashboard(request);
  }

@GET
@Path("/helpdesk-user-dashboard")
@Produces(MediaType.APPLICATION_JSON)
public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {
    return mainService.getHelpDeskDashboard();
}


@POST
@Path("/customer-information")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response customerInformation(@QueryParam("action") String action,JsonNode requestBody) throws Exception {

    if (action == null || action.isBlank()) {
        throw new BadRequestException(
                "Please specify action=create or action=search"
        );
    }

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException("Request body is required");
    }

    switch (action.toLowerCase()) {

        case "create": {

            customerInfoRequestDTO request =objectMapper.treeToValue(requestBody,customerInfoRequestDTO.class);

            customerInfoResponseDTO response =mainService.insertCustomerInformation(request);

            return Response.ok(response).build();
        }

        case "search": {

            custInfoSearchRequestDTO request =objectMapper.treeToValue(requestBody,custInfoSearchRequestDTO.class);

            List<custInfoSearchResponseDTO> response =mainService.searchCustomerInformation(request);

            return Response.ok(response).build();
        }

        default:
            throw new BadRequestException(
                    "Invalid action. Use create or search"
            );
    }
}



@POST
@Path("/activity")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response activity(
        @QueryParam("action") String action,
        JsonNode requestBody) throws Exception {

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

    switch (action.toLowerCase()) {

        case "search": {

            searchActivityRequestDTO request =
                    objectMapper.treeToValue(
                            requestBody,
                            searchActivityRequestDTO.class
                    );

            List<searchActivityResponseDTO> response =
                    mainService.searchActivityLeads(request);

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

            return Response.ok(response).build();
        }

        default:
            throw new BadRequestException(
                    "Invalid action. Allowed actions: search, create"
            );
    }
}

@POST
@Path("/view-report")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response viewReport(JsonNode requestBody) throws Exception {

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

    return Response.ok(response).build();
}

@GET
@Path("/authenticated-user")
@Produces(MediaType.APPLICATION_JSON)
public AuthenticatedUserDTO getAuthenticatedUser(
        @QueryParam("keycloakUserId") String keycloakUserId)
        throws Exception {

    if (keycloakUserId == null || keycloakUserId.isBlank()) {
        throw new BadRequestException("Keycloak user ID is required");
    }

    return mainService.getAuthenticatedUser(keycloakUserId);
}


}