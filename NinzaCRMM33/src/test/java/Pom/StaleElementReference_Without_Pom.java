package Pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReference_Without_Pom {

	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        // --- Open application ---
	        driver.get("http://49.249.28.218:8098/");

	        // --- Login ---
	    WebElement USERNAME = driver.findElement(By.id("username"));
	     WebElement PASSWORD = driver.findElement(By.id("inputPassword"));
	       WebElement LOGIN = driver.findElement(By.xpath("//button[text()='Sign In']"));
	    
	    USERNAME.sendKeys("rmgyantra");
	    PASSWORD.sendKeys("rmgy@9999");
	    LOGIN.click();
	    
	    driver.navigate().refresh();
	    
	    USERNAME.sendKeys("rmgyantra");
	    PASSWORD.sendKeys("rmgy@9999");
	    LOGIN.click();
	    

	}

}
