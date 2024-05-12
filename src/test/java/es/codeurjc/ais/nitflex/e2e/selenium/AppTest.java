package es.codeurjc.ais.nitflex.e2e.selenium;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import es.codeurjc.ais.nitflex.Application;
@SpringBootTest(
		classes = Application.class,
		webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AppTest {
	private WebDriver driver;
	private WebDriverWait wait;
	

	@LocalServerPort
	int port;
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
        this.wait.until(ExpectedConditions.textToBe(By.id("film-title"), "Dune"));
    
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
	 this.wait.until(ExpectedConditions.textToBe(By.id("film-title"), "Dune"));

        assertFalse(driver.getPageSource().contains("Dune"));
    }
	
}
