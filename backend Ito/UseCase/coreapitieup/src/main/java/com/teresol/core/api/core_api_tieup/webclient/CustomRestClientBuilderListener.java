/** brief This folder contains the http client interface which is used to communicate to
the any other service like other microservice or data access service through their
http endpoints.
 *
 * 
 */
package com.teresol.core.api.core_api_tieup.webclient;

import org.eclipse.microprofile.rest.client.RestClientBuilder;
import org.eclipse.microprofile.rest.client.spi.RestClientBuilderListener;
import org.jboss.logging.Logger;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;


public class CustomRestClientBuilderListener implements RestClientBuilderListener {

    private static final Logger LOG = Logger.getLogger(CustomRestClientBuilderListener.class);

    @Override
    public void onNewBuilder(RestClientBuilder builder) {
        LOG.info("Setting connectionTTL: 60000");
        builder.property("resteasy.connectionTTL", Arrays.asList(60000L, TimeUnit.MILLISECONDS));
    }
}