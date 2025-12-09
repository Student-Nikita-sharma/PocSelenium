package comman;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	
	public static String getCellValue(String sheetName, int rowNumber, int colNumber) throws IOException
	{
		File fi=new File(".\\src\\main\\resources\\DataExcel.xlsx");
		FileInputStream fis=new FileInputStream(fi);
		
		Workbook workbook =new XSSFWorkbook(fis);
		
		Sheet sheet=workbook.getSheet(sheetName);
		
		Row row=sheet.getRow(rowNumber);
		
		Cell cell=row.getCell(colNumber);
		
		return cell.getStringCellValue();
	}
	

}
