package org.acme.webClient;
import org.acme.dtos.*;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@RegisterRestClient(configKey = "web-data-access")
@Path("/")
public interface da_api {
    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<loginResponseDTO> fetchloginInformation(
        @Valid loginRequestDTO request
    );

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
}
