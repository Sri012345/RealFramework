package GU_for_Properties_and_excelFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Generic_utilities.ExcelFile;
import Generic_utilities.PropertyFile;
import Generic_utilities.WebDriverFile;
import Pom_Classes.Create_campaign;
import Pom_Classes.Home_page;
import Pom_Classes.Login_page;

public class CreatecampaignwithStatus {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		PropertyFile plib = new PropertyFile();
		ExcelFile elib = new ExcelFile();
		WebDriverFile wlib = new WebDriverFile();
		 String BROWSER = plib.toReadDataFromPropertyFile("browser");
		 String URL = plib.toReadDataFromPropertyFile("url");
		 String USERNAME = plib.toReadDataFromPropertyFile("username");
		 String PASSWORD = plib.toReadDataFromPropertyFile("password");
		 WebDriver driver = null;
	        if (BROWSER.equalsIgnoreCase("Chrome")) {
	        	ChromeOptions options = new ChromeOptions();
	            Map<String, Object> prefs = new HashMap<>();
	            prefs.put("profile.password_manager_leak_detection", false);
	            prefs.put("credentials_enable_service", false);
	            prefs.put("profile.password_manager_enabled", false);
	            options.setExperimentalOption("prefs", prefs);
	            
	            driver = new ChromeDriver(options);
	        } else if (BROWSER.equalsIgnoreCase("Firefox")) {
	            driver = new FirefoxDriver();

	        } else if (BROWSER.equalsIgnoreCase("Edge")) {
	            driver = new EdgeDriver();
	        } else {
	        }
	        
	        //navigate to url

	        wlib.maximise(driver);
	        wlib.implicityWait(driver);
		      driver.get(URL);

		      //Login page
		      Login_page lp = new Login_page(driver);
		      lp.getUSERNAME().sendKeys(USERNAME);
		      lp.getPASSWORD().sendKeys(PASSWORD);
		      lp.getLOGIN().click();
		      
		   // Reading data from Excel file
		      String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
		        String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
		        String STATUS = elib.toReadDataFromExcelFile("Sheet1", 1, 3);
		        
		      //homepage
		        Home_page hp = new Home_page(driver);
		        hp.getCreateCampaign().click();
			    
			 // --- Create Campaign page ---
		        Create_campaign cc = new Create_campaign(driver);
		        cc.getCAMPAIGNNAME().sendKeys(CAMPAIGNNAME);
		        
		        WebElement size = cc.getTARGETSIZE();
		        size.clear();
		        size.sendKeys(TARGETSIZE);
		        
		       cc.getCAMPAIGNSTATUS().sendKeys(STATUS);

		       cc.getCAMPAIGNBTN().click();
		        
		        // --- Wait for toast message ---
		        WebElement toastMsg = hp.getToastMsg();
		        wlib.explicitWait(driver, toastMsg);

		        // --- Validation ---
		        if (toastMsg.getText().contains(CAMPAIGNNAME)) {
		            System.out.println("Campaign is created successfully");
		        } else {
		            System.out.println("Campaign creation failed");
		        }

		     // --- Logout ---
		        WebElement icon = hp.getUserIcon();
		        wlib.ClickOnElement(driver, icon);

			   WebElement logout = hp.getLogout();
		       logout.click();
		        // --- Close browser ---
		        driver.quit();



	}

}
