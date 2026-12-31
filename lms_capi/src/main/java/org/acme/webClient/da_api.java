package org.acme.webClient;
import org.acme.dtos.*;
import org.acme.filters.RrnClientRequestFilter;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@ClientHeaderParam(
    name = "X-Internal-API-Key",
    value = "${leadms.internal-api-key}"
)
@RegisterRestClient(configKey = "web-data-access")
@Path("/")
@RegisterProvider(RrnClientRequestFilter.class)
public interface da_api {
    @POST
    @Path("/branch-user-dashboard")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public branchUserDashboardResponseDTO fetchbranchUserDashboardInformation(@Valid branchUserDashboardRequestDTO branchUserDashboardRequestDTO);

    @GET
    @Path("/helpdesk-user-dashboard")
    @Produces(MediaType.APPLICATION_JSON)
    public helpDeskDashboardResponseDTO fetchhelpDeskDashboardInformation();

    @POST
    @Path("/customer-information")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public tools.jackson.databind.JsonNode fetchcustomerInformation(
        @QueryParam("action") String action,
        tools.jackson.databind.JsonNode requestBody
);
   
    @POST
    @Path("/activity")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public tools.jackson.databind.JsonNode fetchactivityInformation(@QueryParam("action") String action,tools.jackson.databind.JsonNode requestBody
);

@POST
@Path("/view-report")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode fetchViewReport(
        tools.jackson.databind.JsonNode requestBody
);

@GET
@Path("/authenticated-user")
@Produces(MediaType.APPLICATION_JSON)
AuthenticatedUserDTO fetchAuthenticatedUser(
    @QueryParam("keycloakUserId") String keycloakUserId
);

@GET
@Path("/account/{accountNumber}")
@Produces(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode fetchAccountByNumber(
        @PathParam("accountNumber") String accountNumber,
        @QueryParam("leadId") Long leadId
);

@GET
@Path("/branches")
@Produces(MediaType.APPLICATION_JSON)
List<branchDTO> fetchAllBranches();
}
