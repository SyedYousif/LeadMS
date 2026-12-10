package org.acme.webClient;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

// import dto.AuthorizeUserDto;
// import dto.LoginRequestDto;
// import dto.OutwardRTGSFormDto;
// import dto.ReportFilterDto;
// import dto.UserDto;
// import dto.VoucherCancelDto;
// import dto.VoucherDto;
// import dto.VoucherInfoDto;
// import org.acme.dtos.ApiResponse;
import org.acme.dtos.LoginRequestDto;
// import org.acme.dtos.UserInfoDto;

@RegisterRestClient
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface WebClient {

 
    @POST
    @Path("/getuserinfo")
    Response getUserInfo(LoginRequestDto loginRequest);
}