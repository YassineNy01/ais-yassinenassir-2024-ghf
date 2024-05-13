package es.codeurjc.ais.nitflex.smoke;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class SmokeTest {

    @Test
    public void testApplicationIsRunning() {
        // Obtener el host desde las propiedades del sistema
        String host = System.getProperty("host");
        // Verificar que el host no sea nulo ni vacío
        assertTrue(host != null && !host.isEmpty(), "No se proporcionó el host para la prueba de humo");

        // Construir la URL de la aplicación
        String url = "http://" + host + ":8080/";

        // Realizar una solicitud HTTP GET a la URL de la aplicación
        int statusCode = RestAssured.get(url).statusCode();

        // Verificar que la respuesta sea 200 OK
        assertTrue(statusCode == 200, "La aplicación no está en funcionamiento correctamente");
    }
}
