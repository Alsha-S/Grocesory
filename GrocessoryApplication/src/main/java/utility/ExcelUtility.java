package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class ExcelUtility {
	static FileInputStream f;//inbuilt class to input file
	static XSSFWorkbook w;//inbuilt class workbook
	static XSSFSheet s;//inbuilt class input sheet
	public static String getStringData(int a,int b,String sheet) throws 
IOException
	{
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);//inbuilt method used to get a sheet
		XSSFRow r=s.getRow(a);//XSSFRow - inbuilt class to input a row,get row-inbuilt method to get row
		XSSFCell c=r.getCell(b);//XSSFCell-inbuilt class to input a cell,get cell-inbuilt method to get cell
		return c.getStringCellValue();//to get the string value in the cell
	}
	
	public static int getIntegerData(int a,int b,String sheet) throws IOException {
		f=new FileInputStream(Constant.TESTDATA);
		w=new XSSFWorkbook(f);
		s=w.getSheet(sheet);//inbuilt method used to get a sheet
		XSSFRow r=s.getRow(a);//XSSFRow - inbuilt class to input a row,get row-inbuilt method to get row
		XSSFCell c=r.getCell(b);//XSSFCell-inbuilt class to input a cell,get cell-inbuilt method to get cell 	
	int z=(int) c.getNumericCellValue();//type casting
	return z;
	}
	
}
