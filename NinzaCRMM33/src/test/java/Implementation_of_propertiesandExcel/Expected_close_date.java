package Implementation_of_propertiesandExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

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

public class Expected_close_date {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		// Reading common data from properties file
        FileInputStream file = new FileInputStream("./src\\test\\resources\\Ninza.properties");
        Properties prop = new Properties();
        prop.load(file);

        String BROWSER = prop.getProperty("browser");
        String URL = prop.getProperty("url");
        String USERNAME = prop.getProperty("username");
        String PASSWORD = prop.getProperty("password");
        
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
	        } 
	        
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		      driver.get(URL);

		      driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			      driver.get(URL);

			      driver.findElement(By.id("username")).sendKeys(USERNAME);
			       driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
			       driver.findElement(By.xpath("//button[text()='Sign In']")).click();

		      
		   // Reading data from Excel file
		        FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\E33.xlsx");
		        Workbook wb = WorkbookFactory.create(fis1);
		        Sheet sh = wb.getSheet("Sheet1");
		        String CAMPAIGNNAME = sh.getRow(1).getCell(1).getStringCellValue();
		        String TARGETSIZE = sh.getRow(1).getCell(2).getStringCellValue();
			    
			 // --- Create Campaign ---
		        driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		        driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME);

		        WebElement size = driver.findElement(By.name("targetSize"));
		        size.clear();
		        size.sendKeys(TARGETSIZE);
		        
		        Date date =new Date();
		        SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		        sim.format(date);
		        Calendar cal = sim.getCalendar();
		        cal.add(Calendar.DAY_OF_MONTH, 30);
		        String reqdate = sim.format(cal.getTime());
		        driver.findElement(By.name("expectedCloseDate")).sendKeys(reqdate);

		        
		        driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		        
		        // --- Wait for toast message ---
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        WebElement toastMsg = wait.until(
		                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
		        );

		        // --- Validation ---
		        if (toastMsg.getText().contains(CAMPAIGNNAME)) {
		            System.out.println("Campaign is created successfully");
		        } else {
		            System.out.println("Campaign creation failed");
		        }

		        // --- Logout ---
		        WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		        Actions act = new Actions(driver);
		        act.moveToElement(icon).click().perform();

		       WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
		       
		       logout.click();
		       
		        // --- Close browser ---
		        driver.quit();
		

	}

}
