package Pom_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
	public Login_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "username")
	private WebElement USERNAME;
	
	@FindBy(id = "inputPassword")
	private WebElement PASSWORD;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement LOGIN;

	public WebElement getUSERNAME() {
		return USERNAME;
	}

	public WebElement getPASSWORD() {
		return PASSWORD;
	}

	public WebElement getLOGIN() {
		return LOGIN;
	}


}
