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
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import tools.jackson.databind.node.ObjectNode;
import java.util.List;
import java.util.Map;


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
@Path("/BranchUserDashboardDetails")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public branchUserDashboardResponseDTO getBranchUserDashboard(
        @Valid branchUserDashboardRequestDTO request) {

    logger.info("Branch dashboard request received");

    // 1. Extract authenticated Keycloak user ID
    String keycloakUserId = jwt.getSubject();

    if (keycloakUserId == null || keycloakUserId.isBlank()) {
        logger.warn(
                "Branch dashboard request rejected: missing authenticated identity"
        );
        throw new NotAuthorizedException("Invalid Keycloak identity");
    }

    // 2. Retrieve the actual user record from DB2
    AuthenticatedUserDTO authenticatedUser =
            mainService.getAuthenticatedUser(keycloakUserId);

    if (authenticatedUser == null
            || authenticatedUser.getBRANCH_ID() == null
            || authenticatedUser.getBRANCH_CODE() == null) {

        logger.warn(
                "Branch dashboard access denied: user has no valid branch mapping"
        );

        throw new ForbiddenException(
                "No branch is assigned to this user"
        );
    }

    // 3. Override the frontend-provided branch code
    request.setBRANCH_CODE(authenticatedUser.getBRANCH_CODE());

    logger.info("Branch dashboard request authorized");

    // 4. Call DA with the trusted branch code
    return mainService.getBranchUserDashboard(request);
}


  @GET
  @Path("/HelpDeskDashboardDetails")
  @RolesAllowed("HELPDESK_USER")
  @Produces(MediaType.APPLICATION_JSON)
  public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {

    logger.info("Helpdesk dashboard request received");

    try {
        helpDeskDashboardResponseDTO response =
                mainService.getHelpDeskDashboard();

        logger.info("Helpdesk dashboard request completed successfully");

        return response;

    } catch (Exception e) {

        logger.error("Helpdesk dashboard request failed", e);

        throw e;
    }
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

                // Validate draft/submission flag
int isSubmitted = 0;

if (trustedRequest.has("IS_SUBMITTED")
        && !trustedRequest.get("IS_SUBMITTED").isNull()) {

    if (!trustedRequest.get("IS_SUBMITTED").canConvertToInt()) {
        throw new BadRequestException(
                "IS_SUBMITTED must be either 0 or 1"
        );
    }

    isSubmitted = trustedRequest.get("IS_SUBMITTED").asInt();
}

if (isSubmitted != 0 && isSubmitted != 1) {
    throw new BadRequestException(
            "IS_SUBMITTED must be either 0 or 1"
    );
}

trustedRequest.put("IS_SUBMITTED", isSubmitted);

        // Override frontend values with authenticated DB2 values
        trustedRequest.put("BRANCH_CODE", user.getBRANCH_CODE());
        trustedRequest.put("CREATED_BY", user.getUSER_ID());

        logger.info("Customer Information create operation started");

try {
    tools.jackson.databind.JsonNode response =
            mainService.getCustomerInformation(
                    "create", trustedRequest);

    logger.info("Customer Information create operation completed successfully");

    return response;

} catch (Exception e) {
    logger.error("Customer Information create operation failed", e);
    throw e;
}
    }

    // Search will be secured separately in the next step
    // Secure search using the authenticated user's branch
ObjectNode trustedSearchRequest =
        (ObjectNode) requestBody.deepCopy();

trustedSearchRequest.put(
        "BRANCH_CODE",
        user.getBRANCH_CODE()
);

logger.info("Customer Information search operation started");

try {
    tools.jackson.databind.JsonNode response =
            mainService.getCustomerInformation(
                    "search",
                    trustedSearchRequest
            );

    logger.info("Customer Information search operation completed successfully");

    return response;

} catch (Exception e) {
    logger.error("Customer Information search operation failed", e);
    throw e;
}
}


@POST
@Path("/LeadActivity")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public Response getActivityInformation(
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

    if (action.equalsIgnoreCase("create")) {

        if (user.getBRANCH_ID() == null) {
            throw new BadRequestException(
                    "Authenticated user is not assigned to a branch"
            );
        }

        ObjectNode trustedRequest =
                (ObjectNode) requestBody.deepCopy();

        // Set trusted values from the authenticated database user
        trustedRequest.put("CREATED_BY", user.getUSER_ID());
        trustedRequest.put("BRANCH_ID", user.getBRANCH_ID());

        logger.info("Lead Activity create operation started");

        try {
            tools.jackson.databind.JsonNode response =
                    mainService.getActivityInformation(
                            "create",
                            trustedRequest
                    );

            logger.info("Lead Activity create operation completed successfully");

            return Response.ok(response).build();

        } catch (WebApplicationException e) {

            Response downstreamResponse = e.getResponse();

            int status = downstreamResponse != null
                    ? downstreamResponse.getStatus()
                    : Response.Status.INTERNAL_SERVER_ERROR.getStatusCode();

            String errorBody =
                    "{\"success\":false,\"message\":\"Lead activity request failed.\"}";

            if (downstreamResponse != null
                    && downstreamResponse.hasEntity()) {
                errorBody = downstreamResponse.readEntity(String.class);
            }

            logger.warnf(
                    "DA returned HTTP %d during Lead Activity creation: %s",
                    status,
                    errorBody
            );

            return Response.status(status)
                    .entity(errorBody)
                    .type(MediaType.APPLICATION_JSON)
                    .build();

        } catch (Exception e) {
            logger.error("Lead Activity create operation failed", e);
            throw e;
        }
    }

    // SEARCH operation
    if (user.getBRANCH_ID() == null) {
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

    logger.info("Lead Activity search operation started");

    try {
        tools.jackson.databind.JsonNode response =
                mainService.getActivityInformation(
                        "search",
                        trustedSearchRequest
                );

        logger.info("Lead Activity search operation completed successfully");

        return Response.ok(response).build();

    } catch (WebApplicationException e) {

        Response downstreamResponse = e.getResponse();

        int status = downstreamResponse != null
                ? downstreamResponse.getStatus()
                : Response.Status.INTERNAL_SERVER_ERROR.getStatusCode();

        String errorBody =
                "{\"success\":false,\"message\":\"Lead activity search failed.\"}";

        if (downstreamResponse != null
                && downstreamResponse.hasEntity()) {
            errorBody = downstreamResponse.readEntity(String.class);
        }

        logger.warnf(
                "DA returned HTTP %d during Lead Activity search: %s",
                status,
                errorBody
        );

        return Response.status(status)
                .entity(errorBody)
                .type(MediaType.APPLICATION_JSON)
                .build();

    } catch (Exception e) {
        logger.error("Lead Activity search operation failed", e);
        throw e;
    }
}


@POST
@Path("/ViewReport")
@RolesAllowed({"BRANCH_USER", "HELPDESK_USER"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getViewReportInformation(
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("View Report request received");

    if (requestBody == null || !requestBody.isObject()) {
        logger.warn("View Report request rejected: invalid request body");
        throw new BadRequestException("Invalid View Report request");
    }

    try {
        ObjectNode trustedRequest = (ObjectNode) requestBody.deepCopy();

        // Branch user: force their own branch code
        if (securityIdentity.hasRole("BRANCH_USER")) {

            String keycloakUserId = jwt.getSubject();

            if (keycloakUserId == null || keycloakUserId.isBlank()) {
                logger.warn("View Report rejected: missing authenticated identity");
                throw new NotAuthorizedException("Invalid Keycloak identity");
            }

            AuthenticatedUserDTO user =
                    mainService.getAuthenticatedUser(keycloakUserId);

            if (user == null
                    || user.getBRANCH_ID() == null
                    || user.getBRANCH_CODE() == null) {

                logger.warn("View Report denied: branch user has no valid branch mapping");

                throw new ForbiddenException(
                        "No branch is assigned to this user"
                );
            }

            trustedRequest.put("BRANCH_CODE", user.getBRANCH_CODE());

            logger.info("View Report authorized for branch user");
        }

        // Helpdesk users can access reports across branches
        else if (securityIdentity.hasRole("HELPDESK_USER")) {
            logger.info("View Report authorized for helpdesk user");
        }
// Validate draft/submission flag
if (securityIdentity.hasRole("HELPDESK_USER")) {

    // Helpdesk can only see submitted leads.
    trustedRequest.put("IS_SUBMITTED", 1);

    logger.info("Helpdesk report filter applied: submitted leads only");

} else if (securityIdentity.hasRole("BRANCH_USER")) {

    // Branch users can see both drafts and submitted leads.
    // Removing the filter allows both types of records.
    trustedRequest.remove("IS_SUBMITTED");

    logger.info("Branch report filter applied: drafts and submitted leads");
}
        tools.jackson.databind.JsonNode response =
                mainService.getViewReportInformation(trustedRequest);

        logger.info("View Report request completed successfully");

        return response;

    } catch (ForbiddenException | NotAuthorizedException e) {
        throw e;

    } catch (Exception e) {
        logger.error("View Report request failed", e);
        throw e;
    }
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


@POST
@Path("/ValidateLogin")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public AuthenticatedUserDTO validateLogin(
        LoginValidationRequestDTO request) {

    if (request == null || request.getRole() == null
            || request.getRole().isBlank()) {
        throw new BadRequestException("Role selection is required");
    }

    boolean isBranchUser = securityIdentity.hasRole("BRANCH_USER");
    boolean isHelpdeskUser = securityIdentity.hasRole("HELPDESK_USER");

    // Verify that the selected role matches the authenticated Keycloak role
    if ("BRANCH_USER".equalsIgnoreCase(request.getRole())) {

        if (!isBranchUser) {
            throw new ForbiddenException("You are not authorized as a Branch User");
        }

    } else if ("HELPDESK_USER".equalsIgnoreCase(request.getRole())) {

        if (!isHelpdeskUser) {
            throw new ForbiddenException("You are not authorized as a Helpdesk User");
        }

    } else {
        throw new BadRequestException("Invalid role selection");
    }

    // Retrieve the user's authoritative details from DB2
    String keycloakUserId = jwt.getSubject();

    AuthenticatedUserDTO user =
            mainService.getAuthenticatedUser(keycloakUserId);

    if (user == null) {
        throw new ForbiddenException("User is not registered in LeadMS");
    }

    // Validate the submitted branch against the DB2 mapping
    if (isBranchUser) {

        if (user.getBRANCH_ID() == null ||
                user.getBRANCH_CODE() == null) {
            throw new ForbiddenException("No branch is assigned to this user");
        }

        if (request.getBranchCode() == null ||
                !user.getBRANCH_CODE().equalsIgnoreCase(
                        request.getBranchCode().trim())) {
            throw new ForbiddenException("Invalid branch code");
        }
    }

    logger.info("Login validation successful");

    return user;
}

@GET
@Path("/Account/{accountNumber}")
@RolesAllowed("BRANCH_USER")
@Produces(MediaType.APPLICATION_JSON)
public Response getAccountByNumber(
        @PathParam("accountNumber") String accountNumber,
        @QueryParam("leadId") Long leadId) {

    logger.info("Account lookup request received");

    try {
        if (accountNumber == null || accountNumber.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of(
                            "success", false,
                            "message", "Account number is required."
                    ))
                    .build();
        }

        tools.jackson.databind.JsonNode account =
                mainService.getAccountByNumber(
                        accountNumber.trim(), leadId);

        if (account == null || account.isNull()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of(
                            "success", false,
                            "message", "Account number does not exist."
                    ))
                    .build();
        }

        return Response.ok(account).build();

    } catch (jakarta.ws.rs.WebApplicationException e) {

        // Preserve the original HTTP status and response body from DA.
        var daResponse = e.getResponse();

        String responseBody = daResponse.hasEntity()
                ? daResponse.readEntity(String.class)
                : "{\"success\":false,\"message\":\"Account lookup failed.\"}";

        return Response.status(daResponse.getStatus())
                .entity(responseBody)
                .type(MediaType.APPLICATION_JSON)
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
@Path("/Branches")
@RolesAllowed("HELPDESK_USER")
@Produces(MediaType.APPLICATION_JSON)
public List<branchDTO> getAllBranches() {

    logger.info("Helpdesk requested branch list");

    return mainService.getAllBranches();
}
}