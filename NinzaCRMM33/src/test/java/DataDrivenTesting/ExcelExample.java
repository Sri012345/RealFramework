package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelExample {

	public static void main(String[] args) throws IOException, InterruptedException {
	      // Step 1: Load Excel file
	        FileInputStream fis = new FileInputStream("./src\\test\\resources\\E33.xlsx");
	         Workbook wb = WorkbookFactory.create(fis);
	         Sheet sh = wb.getSheet("Sheet1");
	         Row r = sh.getRow(1);
	         Cell C = r.getCell(1);
	        String data = C.getStringCellValue();
		    System.out.println(data);
		    wb.close();


	         
	        

	      
	        
	       
	        
	        

	        
	}

}
