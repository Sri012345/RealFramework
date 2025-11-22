package TestngPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Thread_pool_size {
@Test(invocationCount = 15, threadPoolSize = 10)
	
	public void sample() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com");
		System.out.println("Done");
		driver.close();
		
		
	}

}
