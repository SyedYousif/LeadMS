package org.acme.webClient;
import org.acme.dtos.*;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

/**
 * DataAccessTransaction Interface is used for the communication between Core API and DA Microservice
 * @version 1.0
 * @brief Interface for communication between Core API and DA Microservice Transaction Details
 */
@RegisterRestClient(configKey = "login-data-access")
@Path("/")
public interface da_api {
    @GET
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    public List<loginResponseDTO> fetchloginInformation(@Valid @BeanParam loginRequestDTO loginRequestDTO);
}
