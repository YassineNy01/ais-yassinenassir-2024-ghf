package es.codeurjc.ais.nitflex.e2e.selenium;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import es.codeurjc.ais.nitflex.Application;

@SpringBootTest(
        classes = Application.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FilmCancelTest {

    private WebDriver driver;
    private WebDriverWait wait; 

    @LocalServerPort
    int port;

    @BeforeEach
    public void setup() {
       
        driver = new ChromeDriver();
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCancelButton() {
        // Navegar a la página principal
        this.driver.get("http://localhost:" + this.port + "/");

        // WHEN: Creamos un nueva película
        String title = "Spider-Man: No Way Home";
        String synopsis = "Peter Parker es desenmascarado y por tanto no es capaz de separar su vida normal de los enormes riesgos que conlleva ser un súper héroe.";
        String url = "https://www.themoviedb.org/t/p/w220_and_h330_face/osYbtvqjMUhEXgkuFJOsRYVpq6N.jpg";
        String year = "2021";

        // Hacemos click en "New film"
        driver.findElement(By.xpath("//*[text()='New film']")).click();
        // Rellenamos el formulario
        driver.findElement(By.name("title")).sendKeys(title);
        driver.findElement(By.name("url")).sendKeys(url);
        driver.findElement(By.name("releaseYear")).sendKeys(year);
        driver.findElement(By.name("synopsis")).sendKeys(synopsis);
        // Enviamos el formulario
        driver.findElement(By.id("Save")).click();

        // Navegar a la página de edición de la película creada
        driver.findElement(By.id("edit-film")).click();
        // Hacer clic en el botón "Cancel" y verificar la redirección
        WebElement cancelButton = driver.findElement(By.xpath("//button[contains(text(), 'Cancel')]"));
        cancelButton.click();
        
        assertNotNull(driver.findElement(By.id("edit-film")));
    }
}





