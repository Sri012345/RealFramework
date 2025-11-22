package GU_for_Properties_and_excelFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import Generic_utilities.ExcelFile;
import Generic_utilities.JavaFile;
import Generic_utilities.PropertyFile;
import Generic_utilities.WebDriverFile;
import Pom_Classes.Create_campaign;
import Pom_Classes.Home_page;
import Pom_Classes.Login_page;

public class Create_product {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		PropertyFile plib = new PropertyFile();
		ExcelFile elib = new ExcelFile();
		JavaFile jlib = new JavaFile();
		WebDriverFile wlib = new WebDriverFile();
		 String BROWSER = plib.toReadDataFromPropertyFile("browser");
		 String URL = plib.toReadDataFromPropertyFile("url");
		 String USERNAME = plib.toReadDataFromPropertyFile("username");
		 String PASSWORD = plib.toReadDataFromPropertyFile("password");
		 
		  //Reading the data from excel
	      
		 String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 0);
	        String DROPDOWN1 = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
	        String QUANTITY = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
	        String PRICE = elib.toReadDataFromExcelFile("Sheet1", 1, 3);
	        String DROPDOWN2 = elib.toReadDataFromExcelFile("Sheet1", 1, 4);
	      Random ran = new Random();
	      int randomcount = ran.nextInt(1000);
       
	      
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
	        }
	        //Naavigate to URL
             wlib.maximise(driver);
             wlib.implicityWait(driver);
		      driver.get(URL);

		    //Login page
		      Login_page lp = new Login_page(driver);
		      lp.getUSERNAME().sendKeys(USERNAME);
		      lp.getPASSWORD().sendKeys(PASSWORD);
		      lp.getLOGIN().click();
		      
		      //Homepage
		      Home_page hp = new Home_page(driver);
		      hp.getProductsLink().click();
		      
			   // --- Navigate to Add Product ---
		      
		      Pom_Classes.Create_product cp = new Pom_Classes.Create_product(driver);
		      cp.getADDPRODUCT().click();
		      
		        // --- Fill product details ---
		        cp.getPRODUCTNAME().sendKeys(PRODUCTNAME+ jlib.getRandomNumber());
		        WebElement dropdown1 = cp.getCATEGORY();
		        wlib.selectByVisibleText(dropdown1, DROPDOWN1);
		        
		        WebElement quantity = cp.getQUANTITY();
		        quantity.clear();
		        quantity.sendKeys(QUANTITY);
		        WebElement price = cp.getPRICE();
		        price.clear();
		        price.sendKeys(PRICE);
		        WebElement dropdown2 = cp.getVENDORID();
		        wlib.selectByVisibleText(dropdown2, DROPDOWN2);
		        
		        cp.getADDBTN().click();
		        
		        //verificaton
		        
		        WebElement toastmsg = hp.getToastMsg();
		        wlib.explicitWait(driver, toastmsg);
		        
		        String msg = toastmsg.getText();
		        if (msg.contains(PRODUCTNAME)) {
		        System.out.println("product is created");
		        } else {
		        System.out.println("product not created");
		        }
		        //logout
		        WebElement icon = hp.getUserIcon();
		        wlib.ClickOnElement(driver, icon);
		        WebElement logout = hp.getLogout();
		        wlib.moveToElement(driver, logout);
		        driver.quit();

		        


	}

}
