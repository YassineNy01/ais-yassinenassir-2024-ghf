package es.codeurjc.ais.nitflex.smoke;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = Application.class,
		webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT))
public class SmokeTest {

    @Test
    public void testApplicationIsRunning() {
        String host = System.getProperty("host");
        assertTrue(host != null && !host.isEmpty(), "No se proporcionó el host para la prueba de humo");

        String url = "http://" + host + ":8080/";

        // Realiza una solicitud HTTP GET a la URL de la aplicación
        int statusCode = RestAssured.get(url).statusCode();

        // Verifica que la respuesta sea 200 OK
        assertTrue(statusCode == 200, "La aplicación no está en funcionamiento correctamente");
    }
}
