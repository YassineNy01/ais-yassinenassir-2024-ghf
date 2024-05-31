package es.codeurjc.ais.nitflex.e2e.selenium;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import es.codeurjc.ais.nitflex.Application;

@SpringBootTest(
        classes = Application.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FuncionalidaTest {

    private WebDriver driver;

    @LocalServerPort
    int port;

    @BeforeEach
    public void setup() {
    
        driver = new ChromeDriver();
        driver.get("http://localhost:" + this.port + "/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCreateMovieWithInvalidYear() {
        // WHEN: Intentamos crear una película con un año inválido
        driver.findElement(By.xpath("//*[text()='New film']")).click();
        driver.findElement(By.name("title")).sendKeys("Test Movie");
        driver.findElement(By.name("url")).sendKeys("https://example.com/test.jpg");
        driver.findElement(By.name("releaseYear")).sendKeys("1800");
        driver.findElement(By.name("synopsis")).sendKeys("Invalid year test");
        driver.findElement(By.id("Save")).click();

        // THEN: Verificamos que se muestra el mensaje de error y la película no se crea
        WebElement errorMessage = driver.findElement(By.id("message"));
        assertNotNull(errorMessage);
        assertEquals("Year must be after 1895", errorMessage.getText());
    }
}