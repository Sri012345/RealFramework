package TestngPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IfElse {
	@Test
	
	public void sample() {
		String ExpectedTitle = "Amazon";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com");
		String ActualTitle = driver.getTitle();
		System.out.println(ActualTitle);
		if(ExpectedTitle.equals(ActualTitle)) {
			System.out.println("Pass");
			}
		else{
			System.out.println("Fail");
		}
		driver.close();
	}

}
