package TestngPrograms;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TakesSS {
	@Test
	public void sample() throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		
		Date d = new Date();
	String newdate = d.toString().replace(" ", "_").replace(":", "_");
				TakesScreenshot ts = (TakesScreenshot)driver;
				 File file = ts.getScreenshotAs(OutputType.FILE);
				 File perm = new File("./Screenshot/ninzacrm_" +newdate+ ".png");
				 org.openqa.selenium.io.FileHandler.copy(file, perm);
				
	}

}
