package TestngPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	public void sample() {
		String ExpectedTitle = "Amazon";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		String ActualTitle = driver.getTitle();
		System.out.println(ActualTitle);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(ActualTitle, ExpectedTitle);
		System.out.println("Step 1");
		System.out.println("Step 1");
		soft.assertAll();
		
		
	}

}
