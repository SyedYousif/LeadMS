package org.acme;


import org.acme.dtos.*;
import org.acme.services.*;
import org.acme.util.Utility;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;


@Path("/core-api-login/{version}")
//@Authenticated
public class MainResource{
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

}