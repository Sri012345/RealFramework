package Pom_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_page {
	
	public Home_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Campaigns")
	private WebElement CampaignLink;
	
	@FindBy(linkText = "Products")
	private WebElement ProductsLink;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement CreateCampaign;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement UserIcon;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement Logout;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement ToastMsg;

	public WebElement getCampaignLink() {
		return CampaignLink;
	}

	public WebElement getProductsLink() {
		return ProductsLink;
	}

	public WebElement getCreateCampaign() {
		return CreateCampaign;
	}

	public WebElement getUserIcon() {
		return UserIcon;
	}

	public WebElement getLogout() {
		return Logout;
	}

	public WebElement getToastMsg() {
		return ToastMsg;
	}
	
	
}
