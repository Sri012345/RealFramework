package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Writing_Data_Back_To_Exccel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Product_e33.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
       Sheet sh = wb.getSheet("Sheet2");
      Row r = sh.getRow(0);
      Cell c = r.createCell(1);
      c.setCellValue("Students");
      FileOutputStream fos = new FileOutputStream("./src\\\\test\\\\resources\\\\Product_e33.xlsx");
      wb.write(fos);
      wb.close();

	}

}
