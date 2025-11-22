package DataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Logn_To_Ninza_CRM_using_JSON {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		JSONParser json = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\CommomData.json");
		Object JavaObj = json.parse(reader);
		JSONObject obj = (JSONObject)JavaObj;
		String BROWSER = obj.get("browser").toString();
		 String URL = obj.get("url").toString();
		 String USERNAME = obj.get("username").toString();
		 String PASSWORD = obj.get("password").toString();
		 
	      WebDriver driver = null;
	      
	      if (BROWSER.equals("Chrome")) {
	    	  ChromeOptions options = new ChromeOptions();
	            Map<String, Object> prefs = new HashMap<>();
	            prefs.put("profile.password_manager_leak_detection", false);
	            prefs.put("credentials_enable_service", false);
	            prefs.put("profile.password_manager_enabled", false);
	            options.setExperimentalOption("prefs", prefs);
	         driver = new ChromeDriver(options);
	        } else if (BROWSER.equals("Firefox")) {
	            driver = new FirefoxDriver();

	        } else if (BROWSER.equals("Edge")) {
	            driver = new EdgeDriver();
	        } else {
	        }
	      driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		      driver.get(URL);

		       driver.findElement(By.id("username")).sendKeys(USERNAME);
		       driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		      driver.findElement(By.xpath("//button[text()='Sign In']")).click();



	}

}
