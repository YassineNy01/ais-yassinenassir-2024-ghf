package es.codeurjc.ais.Practica2_yassine_marta;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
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
public class AppTest {
	private WebDriver driver;

	@LocalServerPort
	int port;
	 @BeforeEach
	  public void setUp() {
	        
	         driver = new ChromeDriver();
	    }
	@AfterEach
	  public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	@Test
    public void añadirpeli() {
      
		driver.get("http://localhost:"+this.port+"/");
		
		WebElement newfilms=driver.findElement(By.id("create-film"));
        newfilms.click();
        
        WebElement titleInput = driver.findElement(By.name("title"));
        titleInput.sendKeys("Dune");

        WebElement releaseYearInput = driver.findElement(By.name("releaseYear"));
        releaseYearInput.sendKeys("2021");

        WebElement urlInput = driver.findElement(By.name("url"));
        urlInput.sendKeys("https://www.themoviedb.org/t/p/w220_and_h330_face/m6XWQpT0biTpe5wBGWd60RXmtEX.jpg");

        WebElement synopsisInput = driver.findElement(By.name("synopsis"));
        synopsisInput.sendKeys("En un lejano futuro, la galaxia conocida es gobernada mediante un sistema feudal de casas nobles bajo el mandato del Emperador.");

        WebElement saveButton = driver.findElement(By.id("Save"));
        saveButton.click();
        
        WebElement allfilms=driver.findElement(By.id("all-films"));
        allfilms.click();
        
        assertTrue(driver.getPageSource().contains("Dune"));
     
    }
	@Test
    public void añadirYborrarPeli() {
		driver.get("http://localhost:"+this.port+"/");
		WebElement newfilms=driver.findElement(By.id("create-film"));
        newfilms.click();
        
        WebElement titleInput = driver.findElement(By.name("title"));
        titleInput.sendKeys("Dune");

        WebElement releaseYearInput = driver.findElement(By.name("releaseYear"));
        releaseYearInput.sendKeys("2021");

        WebElement urlInput = driver.findElement(By.name("url"));
        urlInput.sendKeys("https://www.themoviedb.org/t/p/w220_and_h330_face/m6XWQpT0biTpe5wBGWd60RXmtEX.jpg");

        WebElement synopsisInput = driver.findElement(By.name("synopsis"));
        synopsisInput.sendKeys("En un lejano futuro, la galaxia conocida es gobernada mediante un sistema feudal de casas nobles bajo el mandato del Emperador.");

        WebElement saveButton = driver.findElement(By.id("Save"));
        saveButton.click();
        
        WebElement delete=driver.findElement(By.id("remove-film"));
        delete.click();
        
        WebElement allfilms=driver.findElement(By.id("all-films"));
        allfilms.click();
        
        assertFalse(driver.getPageSource().contains("Dune"));
    }
	
}
