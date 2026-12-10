package org.acme;

import org.jboss.logging.Logger;

import org.acme.dtos.ApiResponse;
import org.acme.dtos.LoginRequestDto;
// import org.acme.dtos.UserInfoDto;
import org.acme.dtos.object;
import org.acme.services.MainService;
import jakarta.inject.Inject;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/data-access")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MainResource {

    @Inject 
    MainService mainService; 

    //@Inject
    //birtService birtService;

    @Inject
    Logger logger;

    @POST
    @Path("/getuserinfo")
    public Response getUserInfo(LoginRequestDto loginRequest) {
        System.out.println("message : =====> login method hit with body " + loginRequest.toString());
        try {
            var result = mainService.getUser(loginRequest);

            if (result == null)
                return Response.status(Response.Status.OK)
                        .entity(new ApiResponse(null, "Invalid credentials", false))
                        .build();

            return Response.ok(result)
                    .build();
        } catch (Exception ex) {
            System.err.println("Error creating user");
            return Response.status(Response.Status.OK)
                    .entity(new ApiResponse(null, "Internal Server Error Occured", false))
                    .build();
        }
    }
}