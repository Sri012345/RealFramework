package HardCoding;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddingCloseDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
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
        driver.findElement(By.name("campaignName")).sendKeys("Apple");

        WebElement size = driver.findElement(By.name("targetSize"));
        size.clear();
        size.sendKeys("3");
        
        //Expected close date
        
        Date date = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
        sim.format(date);
        
        Calendar cal = sim.getCalendar();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        String  expecteddate = sim.format(cal.getTime());
        
        
       driver.findElement(By.name("expectedCloseDate")).sendKeys(expecteddate);
        
        driver.findElement(By.name("campaignStatus")).sendKeys("Active");
        
        driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

        
     // --- Wait for toast message ---
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        // --- Validation ---
        if (toastMsg.getText().contains("Apple")) {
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
