
package org.acme.filters;

import org.jboss.logging.Logger;
import org.jboss.logging.MDC;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RequestRrnFilter implements
        ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger logger =
            Logger.getLogger(RequestRrnFilter.class);

    private static final String RRN_HEADER = "X-Request-Reference";
    private static final String RRN_PROPERTY = "requestRrn";

    @Override
    public void filter(ContainerRequestContext requestContext) {

        String rrn = requestContext.getHeaderString(RRN_HEADER);

        if (rrn != null && !rrn.isBlank()) {
            requestContext.setProperty(RRN_PROPERTY, rrn);
            MDC.put("rrn", rrn);
        } else {
            logger.warn("Request received without RRN header");
        }
    }

    @Override
    public void filter(
            ContainerRequestContext requestContext,
            ContainerResponseContext responseContext) {

        String rrn = (String) requestContext.getProperty(RRN_PROPERTY);

        if (rrn != null) {
            responseContext.getHeaders().putSingle(RRN_HEADER, rrn);
            MDC.remove("rrn");
        }
    }
}
