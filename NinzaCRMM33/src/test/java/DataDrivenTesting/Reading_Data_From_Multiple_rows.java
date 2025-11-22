package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Reading_Data_From_Multiple_rows {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Product_e33.xlsx");
           Workbook wb = WorkbookFactory.create(fis);
          Sheet sh = wb.getSheet("Sheet2");
          int rownum = sh.getLastRowNum();
          for(int i=1; i<=rownum; i++) {
             String name = sh.getRow(i).getCell(0).getStringCellValue();
        	  System.out.println(name);
          }
	}

}
