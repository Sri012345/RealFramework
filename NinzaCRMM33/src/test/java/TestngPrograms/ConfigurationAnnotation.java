package TestngPrograms;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
	@Test
	public void Testcase1() {
		Reporter.log("Hello Testcase 1", true);
	}
	@Test
	public void Testcase2() {
		Reporter.log("Hello Testcase 2", true);
	}
	@BeforeSuite
	
	public void beforesuite() {
		Reporter.log("Establish database cponnectivity", true);
		
	}
	@AfterSuite
public void Aftersuite() {
	Reporter.log("close database cponnectivity", true);

	}
	@BeforeTest
public void beforeTest() {
	Reporter.log("For parellel Test", true);
}
	@org.testng.annotations.AfterTest
	
public void AfterTest() {
	Reporter.log("For parellel test", true);

}
	@BeforeClass
public void beforeclass() {
	Reporter.log("Launching the browser", true);
}
	@AfterClass
public void Afterclass() {
	Reporter.log("close the browser", true);

}
	@BeforeMethod
public void beforeMethod() {
	
	Reporter.log("Login to an application", true);
}
	@AfterMethod
public void Aftermethod() {
	Reporter.log("Logout from the application", true);

	
}

}
