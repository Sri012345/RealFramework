package Pom_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Create_campaign {
	
	public Create_campaign(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "campaignName")
	private WebElement CAMPAIGNNAME;
	
	@FindBy(name = "campaignStatus")
	private WebElement CAMPAIGNSTATUS;
	
	@FindBy(name = "targetSize")
	private WebElement TARGETSIZE;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement EXPTDAATE;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement CAMPAIGNBTN;

	public WebElement getCAMPAIGNNAME() {
		return CAMPAIGNNAME;
	}

	public WebElement getCAMPAIGNSTATUS() {
		return CAMPAIGNSTATUS;
	}

	public WebElement getTARGETSIZE() {
		return TARGETSIZE;
	}

	public WebElement getEXPTDAATE() {
		return EXPTDAATE;
	}

	public WebElement getCAMPAIGNBTN() {
		return CAMPAIGNBTN;
	}

}
