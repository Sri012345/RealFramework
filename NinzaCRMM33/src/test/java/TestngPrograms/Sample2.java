package TestngPrograms;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample2 {
	
	@Test

	public void A() {
		Reporter.log("A is excecuted", true);
	}
	@Test
     public void AA() {
 		Reporter.log("AA is excecuted", true);
	}
	@Test
     public void a() {
 		Reporter.log("a is excecuted", true);
 	}
	@Test
     public void BB() {
 		Reporter.log("BB is excecuted", true);
 	}
	@Test
     public void A1() {
 		Reporter.log("A1 is excecuted", true);
 	}
	@Test
     public void AA1() {
 		Reporter.log("AA1 is excecuted", true);
 		
 	}
}
