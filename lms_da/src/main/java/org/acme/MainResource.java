package org.acme;

import java.util.ArrayList;
import java.util.List;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import org.acme.util.Utility;
import org.jboss.logging.Logger;

import org.acme.dtos.*;
import org.acme.services.MainService;

     

@SuppressWarnings("CallToPrintStackTrace")
@Path("/")
public class MainResource {

  @Inject
  MainService mainService;

  @Inject
  Utility utility;

  @GET
  @Path("/login")
  @Produces(MediaType.APPLICATION_JSON)
  public List<loginResponseDTO> getLoginDetails(@Valid @BeanParam loginRequestDTO loginRequestDTOO) {
    try {
      return mainService.getLoginDetails(loginRequestDTOO);
    } catch (Exception e) {
      e.printStackTrace();
      List<loginResponseDTO> loginResponseDTOS = new ArrayList<>();
      loginResponseDTO dto = new loginResponseDTO();
      loginResponseDTOS.add(dto);
      return loginResponseDTOS;
    }
  }

  @POST
  @Path("/branch-user-dashboard")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public branchUserDashboardResponseDTO getBranchUserDashboard(
    @Valid branchUserDashboardRequestDTO request) throws Exception {
    return mainService.getBranchUserDashboard(request);
  }
}