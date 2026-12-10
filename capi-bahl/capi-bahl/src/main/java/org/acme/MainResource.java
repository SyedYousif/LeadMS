package org.acme;

import org.acme.services.MainService;
import org.acme.dtos.LoginRequestDto;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
//import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;



@Path("/capi")
public class MainResource {

    @Inject 
    MainService mainService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/getuserinfo")
    public Response getUserInfo(LoginRequestDto loginRequest) {
        return mainService.getUserInfo(loginRequest);
    }
}

