package Product;
import java.io.IOException;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Config.BaseClass;
import Pom_Classes.Home_page;

@Listeners(Listener.ListenerImplementation.class)

public class CreateProductTest extends BaseClass{
	@Test
	
	public void CreateproductTest() throws EncryptedDocumentException, IOException {
		 //Reading the data from excel
	      
		 String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 0);
	        String DROPDOWN1 = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
	        String QUANTITY = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
	        String PRICE = elib.toReadDataFromExcelFile("Sheet1", 1, 3);
	        String DROPDOWN2 = elib.toReadDataFromExcelFile("Sheet1", 1, 4);
	        String pro = PRODUCTNAME+ jlib.getRandomNumber();
      
		      //Homepage
		      Home_page hp = new Home_page(driver);
		      hp.getProductsLink().click();
		      
			   // --- Navigate to Add Product ---
		      
		      Pom_Classes.Create_product cp = new Pom_Classes.Create_product(driver);
		      cp.getADDPRODUCT().click();
		      
		        // --- Fill product details ---
		        cp.getPRODUCTNAME().sendKeys(pro); 
		        WebElement dropdown1 = cp.getCATEGORY();
		        wlib.selectByVisibleText(dropdown1, DROPDOWN1);
		        
		        WebElement quantity = cp.getQUANTITY();
		        quantity.clear();
		        quantity.sendKeys(QUANTITY);
		        WebElement price = cp.getPRICE();
		        price.clear();
		        price.sendKeys(PRICE);
		        WebElement dropdown2 = cp.getVENDORID();
		        wlib.selectByVisibleText(dropdown2, DROPDOWN2);
		        
		        cp.getADDBTN().click();
		        
		        //verificaton
		        
		        WebElement toastmsg = hp.getToastMsg();
		        wlib.explicitWait(driver, toastmsg);
		        String msg = toastmsg.getText();
		        
		        Assert.assertEquals(msg,"Product "+ pro+" Successfully Added");

	}

}
