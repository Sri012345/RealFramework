package HardCoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // --- Disable Chrome popups ---
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        Random r = new Random();
        int Number = r.nextInt(1000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // --- Open application ---
        driver.get("http://49.249.28.218:8098/");

        // --- Login ---
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        driver.findElement(By.xpath("//a[text()='Products']")).click();

        // --- Navigate to Add Product ---
        driver.findElement(By.xpath("//span[text()='Add Product']")).click();

        // --- Fill product details ---
        driver.findElement(By.name("productName")).sendKeys("Rama"+ Number);

        WebElement quant = driver.findElement(By.name("quantity"));
        quant.clear();
        quant.sendKeys("5");
        
       WebElement price = driver.findElement(By.name("price"));
price.clear();
price.sendKeys("60");

WebElement Vendor = driver.findElement(By.name("vendorId"));
Select selectVendor = new Select(Vendor);
selectVendor.selectByVisibleText("Vendor_31733 - (Electronics)");

WebElement categoryDropdown = driver.findElement(By.name("productCategory"));
Select selectCategory = new Select(categoryDropdown);
selectCategory.selectByVisibleText("Electronics");

driver.findElement(By.xpath("//button[text()='Add']")).click();

WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement toastMsg = wait1.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']")));

// --- Validation ---
if (toastMsg.getText().contains("Rama")) {
    System.out.println("Product is created successfully");
} else {
    System.out.println("Product creation failed");
}

//--- Logout ---
WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
Actions act = new Actions(driver);
act.moveToElement(icon).click().perform();

WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));

logout.click();
     
     

// --- Close browser ---
driver.quit();

	}

}
