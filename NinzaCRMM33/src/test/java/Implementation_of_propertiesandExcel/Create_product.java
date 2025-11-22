package Implementation_of_propertiesandExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Create_product {

	public static void main(String[] args) throws InterruptedException, IOException {

		 FileInputStream file = new FileInputStream("./src\\test\\resources\\Ninza.properties");
	        Properties prop = new Properties();
	        prop.load(file);

	        String BROWSER = prop.getProperty("browser");
	        String URL = prop.getProperty("url");
	        String USERNAME = prop.getProperty("username");
	        String PASSWORD = prop.getProperty("password");
	        
	        //Reading the data from excel
		      
		      FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\Product_e33.xlsx");
		      Workbook wb = WorkbookFactory.create(fis1);
		      Sheet Sh = wb.getSheet("Sheet1");
		      String PRODUCTNAME = Sh.getRow(1).getCell(0).getStringCellValue();
		      String DROPDOWN1 = Sh.getRow(1).getCell(1).getStringCellValue();
		      String QUANTITY = Sh.getRow(1).getCell(2).getStringCellValue();
		      String PRICE = Sh.getRow(1).getCell(3).getStringCellValue();
		      String DROPDOWN2 = Sh.getRow(1).getCell(4).getStringCellValue();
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
		        
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			      driver.get(URL);

			    driver.findElement(By.id("username")).sendKeys(USERNAME);
			    driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
			    driver.findElement(By.xpath("//button[text()='Sign In']")).click();
			    
			   // --- Navigate to Add Product ---
			    driver.findElement(By.linkText("Products")).click();
			        driver.findElement(By.xpath("//span[text()='Add Product']")).click();

			        // --- Fill product details ---
			        driver.findElement(By.name("productName")).sendKeys(PRODUCTNAME+ randomcount);
			        WebElement dropdown1 = driver.findElement(By.name("productCategory"));
			        Select sel = new Select(dropdown1);
			        sel.selectByVisibleText(DROPDOWN1);
			        
			        WebElement quantity = driver.findElement(By.name("quantity"));
			        quantity.clear();
			        quantity.sendKeys(QUANTITY);
			        WebElement price = driver.findElement(By.name("price"));
			        price.clear();
			        price.sendKeys(PRICE);
			        WebElement dropdown2 = driver.findElement(By.name("vendorId"));
			        Select sel1 = new Select(dropdown2);
			        sel1.selectByVisibleText(DROPDOWN2);
			        driver.findElement(By.xpath("//button[text()='Add']")).click();
			        WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
			        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			        wait.until(ExpectedConditions.visibilityOf(toastmsg));
			        String msg = toastmsg.getText();
			        if (msg.contains(PRODUCTNAME)) {
			        System.out.println("product are created");
			        } else {
			        System.out.println("product not created");
			        }
			        WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
			        Actions act = new Actions(driver);
			        act.moveToElement(icon).click().perform();
			        WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
			        act.moveToElement(logout).click().perform();
			        driver.quit();

			        

				    
	}

}
