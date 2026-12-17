package org.acme;


import org.acme.dtos.*;
import org.acme.services.*;
import org.acme.util.Utility;
import org.jboss.logging.Logger;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;


@Path("/core-api")
//@Authenticated
public class MainResource{

  private static final Logger logger =Logger.getLogger(MainResource.class);
  @Inject
  Utility utility;

  @Inject
  MainService mainService;



  @GET
  @Path("/LoginDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public List<loginResponseDTO> getLoginInformation(@BeanParam loginRequestDTO loginRequestDTO) {
    if(loginRequestDTO.getUSER_ID() != 0 ){
      return mainService.getLoginDetail(loginRequestDTO);
    }
    else{
      loginResponseDTO obj = new loginResponseDTO();
      List<loginResponseDTO> loginResponseDTOList = new ArrayList<>();
      loginResponseDTOList.add(obj);
      return loginResponseDTOList;
    }
  }

  @POST
  @Path("/BranchUserDashboardDetails")
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes (MediaType.APPLICATION_JSON)
  public branchUserDashboardResponseDTO getBranchUserDashboard(@Valid branchUserDashboardRequestDTO branchUserDashboardRequestDTO) {
    logger.info("Inside getBranchUserDashboard method of MainResource class");
    return mainService.getBranchUserDashboard(branchUserDashboardRequestDTO);
  }

  @GET
  @Path("/HelpDeskDashboardDetails")
  @Produces(MediaType.APPLICATION_JSON)
  public helpDeskDashboardResponseDTO getHelpDeskDashboard() throws Exception {
    logger.info("Inside getHelpDeskDashboard method of MainResource class");
    return mainService.getHelpDeskDashboard();  
  }

  
@POST
@Path("/CustomerInformation")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getCustomerInformation(
        @QueryParam("action") String action,
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getCustomerInformation method of MainResource class");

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

    return mainService.getCustomerInformation(
            action.toLowerCase(),
            requestBody
    );
}

  
@POST
@Path("/LeadActivity")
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

    return mainService.getActivityInformation(
            action.toLowerCase(),
            requestBody
    );
}

@POST
@Path("/ViewReport")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public tools.jackson.databind.JsonNode getViewReportInformation(
        tools.jackson.databind.JsonNode requestBody) {

    logger.info("Inside getViewReportInformation method of MainResource class");

    if (requestBody == null || requestBody.isNull()) {
        throw new BadRequestException(
                "View report request body is required"
        );
    }

    return mainService.getViewReportInformation(requestBody);
}

}