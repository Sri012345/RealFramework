package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WriteBackData {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		FileInputStream file = new FileInputStream("C:\\Users\\SRI DEVI\\Desktop\\Advance selenium\\NinzaCRMM33\\src\\test\\resources\\Ninza.properties");
	       Properties prop = new Properties();
	       prop.load(file);
	       String Browser =  prop.getProperty("browser");
	       String url = prop.getProperty("Url");
	       String Username = prop.getProperty("username");
	       String Password = prop.getProperty("Password");
	       
	       
	      System.out.println(Browser);
	      System.out.println(url);
	      System.out.println(Username);
	      System.out.println(Password);
	      
	      
	      prop.setProperty("email", "ninza@gmail.com");
	 
	      FileOutputStream fos = new FileOutputStream("C:\\\\Users\\\\SRI DEVI\\\\Desktop\\\\Advance selenium\\\\NinzaCRMM33\\\\src\\\\test\\\\resources\\\\Ninza.properties");
	      prop.store(fos, "Added emaildata");
	     
	      
	      WebDriver driver = null;
	      
	    

	      switch (Browser.toLowerCase()) {
	          case "chrome":
	              driver = new ChromeDriver();
	              break;

	          case "firefox":
	              driver = new FirefoxDriver();
	              break;

	          case "edge":
	              driver = new EdgeDriver();
	              break;

	          default:
	              System.out.println("❌ Invalid browser name in properties file!");
	              return; // stop execution
	      }

	      // Step 4: Perform Selenium actions
	      driver.manage().window().maximize();
	      driver.get(url);

	      WebElement UserID = driver.findElement(By.id("username"));
	      WebElement passID = driver.findElement(By.id("inputPassword"));
	      WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Sign In']"));

	      UserID.sendKeys(Username);
	      passID.sendKeys(Password);
	      loginBtn.click();
	      
	      Thread.sleep(3000);

	      System.out.println("Login attempted using credentials from properties file.");

	      driver.quit();
	      

	}

}
