
package org.acme.filters;

import org.jboss.logging.MDC;

import jakarta.ws.rs.client.ClientRequestContext;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RrnClientRequestFilter implements ClientRequestFilter {

    @Override
    public void filter(ClientRequestContext requestContext) {

        Object rrn = MDC.get("rrn");

        if (rrn != null) {
            requestContext.getHeaders().putSingle(
                "X-Request-Reference",
                rrn.toString()
            );
        }
    }
}
