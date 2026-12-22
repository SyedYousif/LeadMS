
package org.acme;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import org.acme.dtos.LoginRequestDTO;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/core-api/login")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoginResource {

    private static final Logger logger =
            Logger.getLogger(LoginResource.class);

    @ConfigProperty(name = "keycloak.token.url")
    String tokenUrl;

    @ConfigProperty(name = "keycloak.client.id")
    String clientId;

    @ConfigProperty(name = "keycloak.client.secret")
    String clientSecret;

    private final HttpClient httpClient =
            HttpClient.newHttpClient();

    // EXISTING LOGIN ENDPOINT
    @POST
    public Response login(LoginRequestDTO request) {

        if (request == null ||
                request.getUserId() == null ||
                request.getUserId().isBlank() ||
                request.getPassword() == null ||
                request.getPassword().isBlank()) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"message\":\"Username and password are required\"}")
                    .build();
        }

        if (!"branch".equalsIgnoreCase(request.getRole()) &&
                !"helpdesk".equalsIgnoreCase(request.getRole())) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"message\":\"Invalid role selection\"}")
                    .build();
        }

        if ("branch".equalsIgnoreCase(request.getRole()) &&
                (request.getBranchCode() == null ||
                 request.getBranchCode().isBlank())) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"message\":\"Branch code is required\"}")
                    .build();
        }

        try {

            String formData =
                    "grant_type=password" +
                    "&client_id=" + encode(clientId) +
                    "&client_secret=" + encode(clientSecret) +
                    "&username=" + encode(request.getUserId()) +
                    "&password=" + encode(request.getPassword());

            HttpRequest keycloakRequest =
                    HttpRequest.newBuilder()
                            .uri(URI.create(tokenUrl))
                            .header(
                                    "Content-Type",
                                    "application/x-www-form-urlencoded"
                            )
                            .POST(
                                    HttpRequest.BodyPublishers.ofString(
                                            formData
                                    )
                            )
                            .build();

            HttpResponse<String> keycloakResponse =
                    httpClient.send(
                            keycloakRequest,
                            HttpResponse.BodyHandlers.ofString()
                    );

            if (keycloakResponse.statusCode() != 200) {

                logger.warn("Keycloak rejected login request");

                return Response.status(keycloakResponse.statusCode())
                        .entity(keycloakResponse.body())
                        .type(MediaType.APPLICATION_JSON)
                        .build();
            }

            logger.info("Keycloak authentication successful");

            return Response.ok(keycloakResponse.body())
                    .type(MediaType.APPLICATION_JSON)
                    .build();

        } catch (Exception e) {

            logger.error(
                    "Login request failed while communicating with Keycloak",
                    e
            );

            return Response.status(
                    Response.Status.INTERNAL_SERVER_ERROR
            ).entity(
                    "{\"message\":\"Authentication service unavailable\"}"
            ).build();
        }
    }

    // NEW REFRESH TOKEN ENDPOINT
    @POST
    @Path("/refresh")
    public Response refresh(Map<String, String> request) {

        if (request == null ||
                request.get("refreshToken") == null ||
                request.get("refreshToken").isBlank()) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"message\":\"Refresh token is required\"}")
                    .build();
        }

        try {

            String refreshToken = request.get("refreshToken");

            String formData =
                    "grant_type=refresh_token" +
                    "&client_id=" + encode(clientId) +
                    "&client_secret=" + encode(clientSecret) +
                    "&refresh_token=" + encode(refreshToken);

            HttpRequest keycloakRequest =
                    HttpRequest.newBuilder()
                            .uri(URI.create(tokenUrl))
                            .header(
                                    "Content-Type",
                                    "application/x-www-form-urlencoded"
                            )
                            .POST(
                                    HttpRequest.BodyPublishers.ofString(
                                            formData
                                    )
                            )
                            .build();

            HttpResponse<String> keycloakResponse =
                    httpClient.send(
                            keycloakRequest,
                            HttpResponse.BodyHandlers.ofString()
                    );

            if (keycloakResponse.statusCode() != 200) {

                logger.warn("Keycloak refresh request rejected");

                return Response.status(keycloakResponse.statusCode())
                        .entity(keycloakResponse.body())
                        .type(MediaType.APPLICATION_JSON)
                        .build();
            }

            logger.info("Access token refreshed successfully");

            return Response.ok(keycloakResponse.body())
                    .type(MediaType.APPLICATION_JSON)
                    .build();

        } catch (Exception e) {

            logger.error(
                    "Token refresh failed while communicating with Keycloak",
                    e
            );

            return Response.status(
                    Response.Status.INTERNAL_SERVER_ERROR
            ).entity(
                    "{\"message\":\"Token refresh service unavailable\"}"
            ).build();
        }
    }

    private String encode(String value) {
        return URLEncoder.encode(
                value,
                StandardCharsets.UTF_8
        );
    }
}
