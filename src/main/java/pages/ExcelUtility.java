package pages;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String readDataFromExcel(String sheetname,int row,int col) throws EncryptedDocumentException, IOException {
		String excelPath = "./src/test/resources/TestData/Login.xlsx";  
        FileInputStream fis = new FileInputStream(excelPath);
        Workbook wb = WorkbookFactory.create(fis);
        String data=wb.getSheet(sheetname).getRow(row).getCell(col).getStringCellValue();
        return data;
	}
}
