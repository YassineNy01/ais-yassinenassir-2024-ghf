package es.codeurjc.ais.nitflex.smoke;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SmokeTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        driver = new ChromeDriver(options);

        // Inicializamos WebDriverWait con un tiempo de espera explícito de 10 segundos
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testApplicationIsDeployed() {
        String host = System.getProperty("host", "http://localhost:8080");
        if (!host.startsWith("http")) {
            host = "http://" + host;
        }
        driver.get(host);
        WebElement bienvenida = driver.findElement(By.cssSelector(".ui.header"));
        assertEquals("Welcome to Nitflex", bienvenida.getText());
    }
}


