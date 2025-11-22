package TestngPrograms;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test(enabled = false)
	public void Zepto() {
		Reporter.log("Hello Zepto", true);
		
	}
	@Test
public void blinkit() {
		Reporter.log("Hello blinkit", true);

	}
	@Test
public void instamart() {
		Reporter.log("Hello instamart", true);

}

}
