package Config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.internal.GroupsHelper;

import Generic_utilities.ExcelFile;
import Generic_utilities.JavaFile;
import Generic_utilities.PropertyFile;
import Generic_utilities.WebDriverFile;
import Pom_Classes.Home_page;
import Pom_Classes.Login_page;

public class BaseClass {
	
public	PropertyFile plib = new PropertyFile();
public ExcelFile elib = new ExcelFile();
public 	JavaFile jlib = new JavaFile();
public	WebDriverFile wlib = new WebDriverFile();
public	WebDriver driver = null;
public static WebDriver sdriver = null; 
	
@BeforeSuite(groups = "Smoke")
	
	public void beforesuite() {
		Reporter.log("Establish database cponnectivity", true);
		
	}
	@AfterSuite(groups = "Smoke")
public void Aftersuite() {
	Reporter.log("close database cponnectivity", true);

	}
	@BeforeTest(groups = "Smoke")
public void beforeTest() {
	Reporter.log("For parellel Test", true);
}
	@org.testng.annotations.AfterTest(groups = "Smoke")
	
public void AfterTest() {
	Reporter.log("For parellel test", true);

}
	//@Parameters("BROWSER")
	@BeforeClass(groups = "Smoke")
public void beforeclass() throws IOException {
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		//String BROWSER = browser;
		//String BROWSER = System.getProperty("browser");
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
		sdriver=driver;
                
          wlib.maximise(driver);
          wlib.implicityWait(driver);
}
	@AfterClass(groups = "Smoke")
public void Afterclass() {
		driver.close();

}
	@BeforeMethod(groups = "Smoke")
public void beforeMethod() throws IOException {
		 String URL = plib.toReadDataFromPropertyFile("url");
		 String USERNAME = plib.toReadDataFromPropertyFile("username");
		 String PASSWORD = plib.toReadDataFromPropertyFile("password");
		 driver.get(URL);
	      
	      //Login page
	      Login_page lp = new Login_page(driver);
	      lp.getUSERNAME().sendKeys(USERNAME);
	      lp.getPASSWORD().sendKeys(PASSWORD);
	      lp.getLOGIN().click();
	
}
	@AfterMethod(groups = "Smoke")
public void Aftermethod() {
		
        Home_page hp = new Home_page(driver);
		
		 WebElement icon = hp.getUserIcon();
	        wlib.ClickOnElement(driver, icon);

	       WebElement logout = hp.getLogout();
	       logout.click();

	
}

}
