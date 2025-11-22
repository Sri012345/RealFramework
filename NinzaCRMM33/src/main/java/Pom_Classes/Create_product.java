package Pom_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Create_product {
	
	public Create_product(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement ADDPRODUCT;
	
	@FindBy(name = "productName")
	private WebElement PRODUCTNAME;
	
	@FindBy(name = "productCategory")
	private WebElement CATEGORY;
	
	@FindBy(name = "quantity")
	private WebElement QUANTITY;
	
	@FindBy(name = "price")
	private WebElement PRICE;
	
	@FindBy(name = "vendorId")
	private WebElement VENDORID;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement ADDBTN;

	public WebElement getADDPRODUCT() {
		return ADDPRODUCT;
	}

	public WebElement getPRODUCTNAME() {
		return PRODUCTNAME;
	}

	public WebElement getCATEGORY() {
		return CATEGORY;
	}

	public WebElement getQUANTITY() {
		return QUANTITY;
	}

	public WebElement getPRICE() {
		return PRICE;
	}

	public WebElement getVENDORID() {
		return VENDORID;
	}

	public WebElement getADDBTN() {
		return ADDBTN;
	}

}
