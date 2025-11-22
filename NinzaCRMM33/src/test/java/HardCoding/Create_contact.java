package HardCoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Create_contact {

	public static void main(String[] args) {
		ChromeOptions settings = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        settings.setExperimentalOption("prefs", prefs);
        WebDriver driver = new ChromeDriver(settings);
        driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // --- Open application ---
        driver.get("http://49.249.28.218:8098/");

        // --- Login ---
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();
        
        // --- Create Campaign ---
        driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
        driver.findElement(By.name("campaignName")).sendKeys("Orange");

        WebElement size = driver.findElement(By.name("targetSize"));
        size.clear();
        size.sendKeys("3");
        driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
        WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        wait.until(ExpectedConditions.visibilityOf(toastmsg));
        String msg = toastmsg.getText(); 
        if(msg.contains("Orange")) {
        	System.out.println("Campaign is created"); }
        else { System.out.println("Capmaign is not created");
        }
        driver.findElement(By.xpath("//button[text() = '✖︎']")).click();
        driver.findElement(By.linkText("Contacts")).click(); 
        driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
        
        //fill the details
        driver.findElement(By.name("organizationName")).sendKeys("Qspider"); 
        driver.findElement(By.name("title")).sendKeys("Franchise"); 
        driver.findElement(By.name("contactName")).sendKeys("Ramesh");
        driver.findElement(By.name("mobile")).sendKeys("0123456799"); 
        
     // Click on the '+' SVG icon
        driver.findElement(By.xpath("//*[name()='svg' and contains(@data-icon,'plus')]")).click();

        // Get all window IDs
        Set<String> allSessionID = driver.getWindowHandles();

        // Get current (parent) window ID
        String currentID = driver.getWindowHandle();

        // Remove parent ID from the set
        allSessionID.remove(currentID);

        // Switch control to the new (child) window
        for (String handle : allSessionID) {
            if (!handle.equals(currentID)) {
                driver.switchTo().window(handle);
                break;
            }
        }    
        
        WebElement campaignID = driver.findElement(By.id("search-criteria"));
        campaignID.click();

        Select sel = new Select(campaignID);
        sel.selectByVisibleText("Campaign Name");

        driver.findElement(By.xpath("//button[text()='Select']")).click();
        
     // --- Switch back to Parent Window ---
        driver.switchTo().window(currentID);

        // --- Click on 'Create Contact' button ---
        driver.findElement(By.xpath("//button[text()='Create Contact']")).click();

        // --- Wait for and validate Toast Message ---
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMsg1 = wait1.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );
        String msg1 = toastMsg1.getText();

        if (msg1.contains("Ramesh")) {
            System.out.println("Contact is created");
        } else {
            System.out.println("Contact is not created");
        }

        // --- Logout ---
        WebElement userIcon = driver.findElement(By.xpath("//div[@class='user-icon']"));
        Actions act = new Actions(driver);
        act.moveToElement(userIcon).click().perform();

        driver.findElement(By.xpath("//div[text()='Logout ']")).click();

        // --- Close Browser ---
        driver.quit();
	}

}
