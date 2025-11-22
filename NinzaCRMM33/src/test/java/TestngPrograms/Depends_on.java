package TestngPrograms;

import org.testng.annotations.Test;

public class Depends_on {
@Test
	
	public void CreateAccount() {
		System.out.println("Account is Created");
		
	}
	@Test(dependsOnMethods = "CreateAccount")

public void updateAccount() {
		System.out.println("Account is updated");

		
	}
	@Test(dependsOnMethods = "CreateAccount , updateAccount")

public void deleteAccount() {
		System.out.println("Account is deleted");

	
}

}
