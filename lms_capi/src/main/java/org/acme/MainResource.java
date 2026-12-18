package org.acme;


import org.acme.dtos.*;
import org.acme.services.*;
import org.acme.util.Utility;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

import io.quarkus.security.Authenticated;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import tools.jackson.databind.node.ObjectNode;
import java.util.List;


@Path("/core-api")
@Authenticated
public class MainResource{

  private static final Logger logger =Logger.getLogger(MainResource.class);
  @Inject
  Utility utility;

  @Inject
  MainService mainService;

  @Inject
JsonWebToken jwt;

@Inject
SecurityIdentity securityIdentity;



  @POST
@Path("/LoginDetails")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public List<loginResponseDTO> getLoginInformation(
        @Valid loginRequestDTO request) {

    if (request == null
            || request.getUSER_NAME() == null
            || request.getUSER_NAME().isBlank()) {

        throw new BadRequestException("Username is required");
    }

    return mainService.getLoginDetail(request);
}

  
@POST
@Path("/BranchUserDashboardDetails")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public branchUserDashboardResponseDTO getBranchUserDashboard(
        @Valid branchUserDashboardRequestDTO request) {

    logger.info("Inside getBranchUserDashboard method of MainResource class");

    // 1. Extract authenticated Keycloak user ID
    String keycloakUserId = jwt.getSubject();

    if (keycloakUserId == null || keycloakUserId.isBlank()) {
        throw new NotAuthorizedException("Invalid Keycloak identity");
    }

    // 2. Retrieve the actual user record from DB2
    AuthenticatedUserDTO authenticatedUser =
            mainService.getAuthenticatedUser(keycloakUserId);

    if (authenticatedUser == null
            || authenticatedUser.getBRANCH_ID() == null
            || authenticatedUser.getBRANCH_CODE() == null) {

        throw new ForbiddenException(
                "No branch is assigned to this user"
        );
    }

    // 3. Override the frontend-provided branch code
    request.setBRANCH_CODE(authenticatedUser.getBRANCH_CODE());

    // 4. Call DA with the trusted branch code
    return mainService.getBranchUserDashboard(request);
}


  @GET
  @Path("/HelpDeskDashboardDetails")
  @RolesAllowed("HELPDESK_USER")
  @Produces(MediaType.APPLICATION_JSON)
  public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {
    logger.info("Inside getHelpDeskDashboard method of MainResource class");
    return mainService.getHelpDeskDashboard();  
  }

  

@POST
@Path("/CustomerInformation")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getCustomerInformation(
        @QueryParam("action") String action,
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getCustomerInformation method of MainResource class");

    if (action == null || action.isBlank()) {
        throw new BadRequestException(
                "Please specify action=create or action=search");
    }

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException("Request body is required");
    }

    if (!action.equalsIgnoreCase("create")
            && !action.equalsIgnoreCase("search")) {
        throw new BadRequestException(
                "Invalid action. Allowed actions: create, search");
    }

    // Authenticate the user using the validated Keycloak token
    String keycloakUserId = jwt.getSubject();

    if (keycloakUserId == null || keycloakUserId.isBlank()) {
        throw new NotAuthorizedException("Invalid Keycloak identity");
    }

    AuthenticatedUserDTO user =mainService.getAuthenticatedUser(keycloakUserId);

    if (user == null
            || user.getBRANCH_ID() == null
            || user.getBRANCH_CODE() == null) {
        throw new ForbiddenException(
                "No branch is assigned to this user");
    }

    if (action.equalsIgnoreCase("create")) {

        ObjectNode trustedRequest =
                (ObjectNode) requestBody.deepCopy();

        // Override frontend values with authenticated DB2 values
        trustedRequest.put("BRANCH_CODE", user.getBRANCH_CODE());
        trustedRequest.put("CREATED_BY", user.getUSER_ID());

        return mainService.getCustomerInformation(
                "create", trustedRequest);
    }

    // Search will be secured separately in the next step
    // Secure search using the authenticated user's branch
ObjectNode trustedSearchRequest =
        (ObjectNode) requestBody.deepCopy();

trustedSearchRequest.put(
        "BRANCH_CODE",
        user.getBRANCH_CODE()
);

return mainService.getCustomerInformation(
        "search",
        trustedSearchRequest
);
}


  
@POST
@Path("/LeadActivity")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getActivityInformation(
        @QueryParam("action") String action,
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getActivityInformation method of MainResource class");

    if (action == null || action.isBlank()) {
        throw new BadRequestException(
                "Please specify action=create or action=search"
        );
    }

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException("Request body is required");
    }

    if (!action.equalsIgnoreCase("create")
            && !action.equalsIgnoreCase("search")) {
        throw new BadRequestException(
                "Invalid action. Allowed actions: create, search"
        );
    }

    if (action.equalsIgnoreCase("create")) {

        String keycloakUserId = jwt.getSubject();

        if (keycloakUserId == null || keycloakUserId.isBlank()) {
            throw new NotAuthorizedException("Invalid Keycloak identity");
        }

        AuthenticatedUserDTO user =
                mainService.getAuthenticatedUser(keycloakUserId);

        if (user == null || user.getUSER_ID() == null) {
            throw new NotAuthorizedException(
                    "Authenticated user not found in database"
            );
        }

        ObjectNode trustedRequest =
                (ObjectNode) requestBody.deepCopy();

        trustedRequest.put("CREATED_BY", user.getUSER_ID());

        if (user.getBRANCH_ID() == null) {
    throw new BadRequestException(
            "Authenticated user is not assigned to a branch"
    );
}

trustedRequest.put("BRANCH_ID", user.getBRANCH_ID());

        return mainService.getActivityInformation(
                "create",
                trustedRequest
        );
    }

    String keycloakUserId = jwt.getSubject();

if (keycloakUserId == null || keycloakUserId.isBlank()) {
    throw new NotAuthorizedException("Invalid Keycloak identity");
}

AuthenticatedUserDTO user =
        mainService.getAuthenticatedUser(keycloakUserId);

if (user == null || user.getBRANCH_ID() == null) {
    throw new ForbiddenException(
            "No branch is assigned to this user"
    );
}

ObjectNode trustedSearchRequest =
        (ObjectNode) requestBody.deepCopy();

// Always override any frontend-supplied branch ID
trustedSearchRequest.put(
        "BRANCH_ID",
        user.getBRANCH_ID()
);

return mainService.getActivityInformation(
        "search",
        trustedSearchRequest
);
}

@POST
@Path("/ViewReport")
@RolesAllowed({"BRANCH_USER", "HELPDESK_USER"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getViewReportInformation(
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getViewReportInformation method of MainResource class");

    if (requestBody == null || !requestBody.isObject()) {
        throw new BadRequestException("Invalid View Report request");
    }

    ObjectNode trustedRequest = (ObjectNode) requestBody.deepCopy();

    // Branch user: force their own branch code
    if (securityIdentity.hasRole("BRANCH_USER")) {

        String keycloakUserId = jwt.getSubject();

        AuthenticatedUserDTO user =
                mainService.getAuthenticatedUser(keycloakUserId);

        if (user == null
                || user.getBRANCH_ID() == null
                || user.getBRANCH_CODE() == null) {

            throw new ForbiddenException(
                    "No branch is assigned to this user"
            );
        }

        trustedRequest.put("BRANCH_CODE", user.getBRANCH_CODE());
    }

    return mainService.getViewReportInformation(trustedRequest);
}

@GET
@Path("/AuthenticatedUserDetails")
@RolesAllowed({"BRANCH_USER", "HELPDESK_USER"})
@Produces(MediaType.APPLICATION_JSON)
public AuthenticatedUserDTO getAuthenticatedUserDetails() {

    String keycloakUserId = jwt.getSubject();

    if (keycloakUserId == null || keycloakUserId.isBlank()) {
        throw new NotAuthorizedException("Invalid Keycloak identity");
    }

    return mainService.getAuthenticatedUser(keycloakUserId);
}

}