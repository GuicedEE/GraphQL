package com.guicedee.vertx.graphql.test;

import com.google.inject.Guice;
import com.guicedee.vertx.graphql.gateway.RemoteGraphQLSchemaProvider;
import graphql.schema.idl.RuntimeWiring;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OptionalGatewayTest {
    @Test
    void disabledGatewayCanBeInspectedAndInjectedWithoutItsTransport() {
        String previous = System.setProperty("GRAPHQL_GATEWAY_ENABLED", "false");
        try {
            var provider = Guice.createInjector().getInstance(RemoteGraphQLSchemaProvider.class);
            assertTrue(provider.getTypeDefinitions().types().isEmpty());
            var wiring = RuntimeWiring.newRuntimeWiring();
            assertSame(wiring, provider.configureWiring(wiring));
        } finally {
            if (previous == null) System.clearProperty("GRAPHQL_GATEWAY_ENABLED");
            else System.setProperty("GRAPHQL_GATEWAY_ENABLED", previous);
        }
    }
}
