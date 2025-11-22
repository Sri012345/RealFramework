package Campaign;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Config.BaseClass;
import Pom_Classes.Create_campaign;
import Pom_Classes.Home_page;

@Listeners(Listener.ListenerImplementation.class)

public class CreateCampaignTest extends BaseClass {
	@Test(groups = "Smoke")
	
	
	public void CreateCampaignWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {    
		   // Reading data from Excel file
		        String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
		        String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
		       String Alpha = CAMPAIGNNAME + jlib.randomAlphabets();
		     //homepage
		        Home_page hp = new Home_page(driver);
		        hp.getCreateCampaign().click();
			    
			 // --- Create Campaign page ---
		        Create_campaign cc = new Create_campaign(driver);
		        cc.getCAMPAIGNNAME().sendKeys(Alpha);
		        
		        WebElement size = cc.getTARGETSIZE();
		        size.clear();
		        size.sendKeys(TARGETSIZE);
		       cc.getCAMPAIGNBTN().click();
		        
		        // --- Wait for toast message ---
		        WebElement toastMsg = hp.getToastMsg();
		        wlib.explicitWait(driver, toastMsg);
		        String msg = toastMsg.getText();


		        // --- Validation ---
		        Assert.assertEquals(msg,"Campaign "+Alpha+" Successfully Added");

	}
	@Test(groups = "Smoke")
public void CreateCampaignWithStatusTest() throws EncryptedDocumentException, IOException {
	      
	   // Reading data from Excel file
	      String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
	        String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
	        String STATUS = elib.toReadDataFromExcelFile("Sheet1", 1, 3);
		       String Alpha = CAMPAIGNNAME + jlib.randomAlphabets();

	        
	      //homepage
	        Home_page hp = new Home_page(driver);
	        hp.getCreateCampaign().click();
		    
		 // --- Create Campaign page ---
	        Create_campaign cc = new Create_campaign(driver);
	        cc.getCAMPAIGNNAME().sendKeys(Alpha);
	        
	        WebElement size = cc.getTARGETSIZE();
	        size.clear();
	        size.sendKeys(TARGETSIZE);
	        
	       cc.getCAMPAIGNSTATUS().sendKeys(STATUS);

	       cc.getCAMPAIGNBTN().click();
	        
	        // --- Wait for toast message ---
	        WebElement toastMsg = hp.getToastMsg();
	        wlib.explicitWait(driver, toastMsg);
	        String msg = toastMsg.getText();

	        // --- Validation ---
	        Assert.assertEquals(msg,"Campaign "+Alpha+" Successfully Added");
	}
	@Test
public void CreateCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException {
		   // Reading data from Excel file
			       String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet1", 1, 1);
			        String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet1", 1, 2);
				       String Alpha = CAMPAIGNNAME + jlib.randomAlphabets();

			      //homepage
			        Home_page hp = new Home_page(driver);
			        hp.getCreateCampaign().click();
				    
				 // --- Create Campaign page ---
			        Create_campaign cc = new Create_campaign(driver);
			        cc.getCAMPAIGNNAME().sendKeys(Alpha);
			        
			        WebElement size = cc.getTARGETSIZE();
			        size.clear();
			        size.sendKeys(TARGETSIZE);
			        
		        
		        Date date =new Date();
		        SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		        sim.format(date);
		        Calendar cal = sim.getCalendar();
		        cal.add(Calendar.DAY_OF_MONTH, 30);
		        String reqdate = sim.format(cal.getTime());
		        cc.getEXPTDAATE().sendKeys(jlib.getExpectedDate());
                 cc.getCAMPAIGNBTN().click();
		        
		        // --- Wait for toast message ---
 		        WebElement toastMsg = hp.getToastMsg();
		        wlib.explicitWait(driver, toastMsg);
		        String msg = toastMsg.getText();


		        // --- Validation ---
		        Assert.assertEquals(msg,"Campaign "+Alpha+" Successfully Added");
		       

}
	

}
