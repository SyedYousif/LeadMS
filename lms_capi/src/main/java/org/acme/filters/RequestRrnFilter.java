package org.acme.filters;

import java.util.UUID;

import org.jboss.logging.MDC;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RequestRrnFilter implements
        ContainerRequestFilter, ContainerResponseFilter {

    private static final String RRN_HEADER = "X-Request-Reference";
    private static final String RRN_PROPERTY = "requestRrn";

    @Override
    public void filter(ContainerRequestContext requestContext) {

        String rrn = UUID.randomUUID().toString();

        requestContext.setProperty(RRN_PROPERTY, rrn);

        MDC.put("rrn", rrn);
    }

    @Override
    public void filter(
            ContainerRequestContext requestContext,
            ContainerResponseContext responseContext) {

        String rrn = (String) requestContext.getProperty(RRN_PROPERTY);

        if (rrn != null) {
            responseContext.getHeaders().putSingle(RRN_HEADER, rrn);
        }

        MDC.remove("rrn");
    }
}
