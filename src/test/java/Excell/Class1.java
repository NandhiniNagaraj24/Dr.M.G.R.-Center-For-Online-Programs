package Excell;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Class1 {
	
	
	public static void main(String[] args) throws IOException {
		String fileLocation = "//test-data/TextDataExcel.xlsx";
		//FileInputStream fis = new FileInputStream(fileLocation);
		XSSFWorkbook Workbook = new XSSFWorkbook(fileLocation);
		XSSFSheet sheet = Workbook.getSheetAt(0);
		XSSFRow row = sheet.getRow(1);
		XSSFCell cell = row.getCell(0);
		String value = cell.getStringCellValue();
		System.out.println(value);
		
			
			

		
		
		//Workbook.close();
	
	
	}
	

}
