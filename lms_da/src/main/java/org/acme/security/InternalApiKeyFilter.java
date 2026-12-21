package org.acme.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class InternalApiKeyFilter implements ContainerRequestFilter {

    @Inject
    @ConfigProperty(name = "leadms.internal-api-key")
    String expectedApiKey;

    @Override
    public void filter(ContainerRequestContext requestContext) {

        String providedApiKey =
                requestContext.getHeaderString("X-Internal-API-Key");

        if (providedApiKey == null
                || providedApiKey.isBlank()
                || !MessageDigest.isEqual(
                        expectedApiKey.getBytes(StandardCharsets.UTF_8),
                        providedApiKey.getBytes(StandardCharsets.UTF_8))) {

            requestContext.abortWith(
                    Response.status(Response.Status.UNAUTHORIZED)
                            .entity("Unauthorized: Invalid or missing API key")
                            .type(MediaType.TEXT_PLAIN)
                            .build()
            );
        }
    }
}
