package myshop_excelutil_pkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Myshop_util_class {
	public static int getcellCount;
	public static String getCellvalue (String xl,String Sheet,int r,int c) {
		try {
			FileInputStream f1=new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			XSSFCell cell=wb.getSheet(Sheet).getRow(r).getCell(c);
			if (cell.getCellType()==CellType.STRING) {
				return cell.getStringCellValue();
			}
			else {
				double v=cell.getNumericCellValue();
				int val=(int)v;//typecasting
				return String.valueOf(val);
				
			}
		}
		catch(Exception e){
			return "";
		}
	}
	public static int getRowCount(String xl,String Sheet) {
		try {
			FileInputStream f1= new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
		
			return wb.getSheet(Sheet).getLastRowNum();
		}
		catch(Exception e) {
			return 0;

		}}
	public static int getcellCount(String xl, String sheet, int r) throws IOException {
		
		try {
			FileInputStream f1=new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			return wb.getSheet(sheet).getRow(r).getLastCellNum();
		}
		catch(Exception e) {
			return 0;
		}}

}
