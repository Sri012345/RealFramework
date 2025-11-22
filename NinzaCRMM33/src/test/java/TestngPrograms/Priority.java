package TestngPrograms;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority = 1)
	
	public void CreateAccount() {
		System.out.println("Account is Created");
		
	}
	@Test(priority = 2)

public void updateAccount() {
		System.out.println("Account is updated");

		
	}
	@Test(priority = 3)

public void deleteAccount() {
		System.out.println("Account is deleted");

	
}

}
