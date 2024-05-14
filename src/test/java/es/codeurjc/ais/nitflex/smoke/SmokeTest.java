package es.codeurjc.ais.nitflex.smoke;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class SmokeTest {

    @Test
    public void testApplicationIsDeployed(){
        String host = System.getProperty("host");
        assertNotNull(host, "The host variable must be provided");
    }
}
