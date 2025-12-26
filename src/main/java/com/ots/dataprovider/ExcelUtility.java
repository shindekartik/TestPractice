package com.ots.dataprovider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelUtility {
	
	static XSSFWorkbook wb;
	@Test
	public static Object[][] getData(String sheetName)
	{
		
		try {
			wb=new XSSFWorkbook(new FileInputStream(System.getProperty("user.dir")+"/TestData/TestData.xlsx"));
		
		} 
		catch (IOException e) {
			
			System.out.println("Could not read excel"+e.getMessage());
		}
		
		XSSFSheet sheet=wb.getSheet(sheetName);
		int rows=sheet.getPhysicalNumberOfRows();
		int column=sheet.getRow(0).getPhysicalNumberOfCells();
		
//		without header
		/*Object arr[][]=new Object[rows][column];
		for(int i=0; i<rows; i++)
		{
			for(int j=0; j<column; j++)
			{
				arr[i][j]=getCellData(sheetName, i, j);
			}
		}
	
		return arr;*/
//		with header in excel
		
		Object arr[][]=new Object[rows-1][column];
		for(int i=1; i<rows; i++)
		{
			for(int j=0; j<column; j++)
			{
				arr[i-1][j]=getCellData(sheetName, i, j);
			}
		}
	
		return arr;
		
	}
	
	public static String getCellData(String sheetName, int row, int column) 
	{
		
		XSSFCell cell=wb.getSheet(sheetName).getRow(row).getCell(column);
		CellType cellType= cell.getCellType();
		String dataString="";
		
		if(cellType==CellType.STRING)
		{
			dataString=cell.getStringCellValue();
		}
		else if(cellType==CellType.BOOLEAN)
		{
			Boolean valueBoolean=cell.getBooleanCellValue();
			dataString=String.valueOf(valueBoolean);
		}
		else if(cellType==CellType.NUMERIC)
		{
			double value=cell.getNumericCellValue();
			dataString=String.valueOf(value);
		}
		else if(cellType==CellType.BLANK)
		{
			dataString="";
		}
		return dataString;
		
	}


}
