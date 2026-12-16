package org.acme;

import io.quarkus.security.Authenticated;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/auth-test")
@Authenticated
public class AuthTestResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String testAuthentication() {
        return "Keycloak authentication successful!";
    }
}