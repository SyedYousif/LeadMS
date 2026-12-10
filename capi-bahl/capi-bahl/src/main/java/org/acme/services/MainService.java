package org.acme.services;

// import org.acme.dtos.ApiResponse;
import org.acme.dtos.LoginRequestDto;
// import org.acme.dtos.UserInfoDto;
import org.acme.webClient.WebClient;

import org.jboss.logging.Logger;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@ApplicationScoped 
public class MainService {
    
    @Inject 
    Logger logger;

    @Inject
    @RestClient 
    WebClient webClient;

    public Response getUserInfo(LoginRequestDto loginRequestDto) {
        return webClient.getUserInfo(loginRequestDto); 
    }
}
