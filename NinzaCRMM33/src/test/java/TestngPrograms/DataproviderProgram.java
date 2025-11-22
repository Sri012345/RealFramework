package TestngPrograms;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderProgram {
	
	@Test(dataProvider = "LoginDetails")
	public void sample(String un, String pwd) {
		System.out.println(un + "===="+ pwd);
		
	}
	
@DataProvider
	public Object[][] LoginDetails() {
		Object[][] obj = new Object[2][2];
		obj[0][0] = "amrutha";
		obj[0][1] = "amrutha@123";
		
		obj[1][0] = "Sudipta";
		 obj[1][1] = "S@123";
		 
		 return obj;
		 
		 

	}

}
