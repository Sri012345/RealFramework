package TestngPrograms;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvidderWithExcel {
	@Test(dataProvider = "LoginDetails")
	public void sample(String un, String pwd) {
		ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // --- Open application ---
        driver.get("http://49.249.28.218:8098/");

        // --- Login ---
        driver.findElement(By.id("username")).sendKeys(un);
        driver.findElement(By.id("inputPassword")).sendKeys(pwd);
	}
	
	
	@DataProvider
	public Object[][] LoginDetails() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\E33.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		int rowcount = sh.getLastRowNum();
		
		Object[][] obj = new Object[rowcount][2];
		for(int i=0; i<rowcount; i++) {
			obj[i][0]= sh.getRow(i+1).getCell(0).getStringCellValue();
			obj[i][1]= sh.getRow(i+1).getCell(1).getStringCellValue();

		}
		
		 
		 return obj;
		 
		 

	}


}
