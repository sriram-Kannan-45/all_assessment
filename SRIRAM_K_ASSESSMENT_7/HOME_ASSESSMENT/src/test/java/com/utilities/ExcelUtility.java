package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelUtility 

{
	
	@DataProvider(name = "validData" , parallel = true)
	public Object [][] validData() throws IOException
	{
		Object[][] arrObj = excelDataProvider("sheet1");
		
		return arrObj;
	}
	
	@DataProvider(name = "invalidData" , parallel = true)
	public Object [][] invalidData() throws IOException
	{
		Object[][] arrObj = excelDataProvider("sheet2");
		
		return arrObj;
	}
	
	@DataProvider(name = "existsData" , parallel = true)
	public Object [][] excitingUser() throws IOException
	{
		Object[][] arrObj = excelDataProvider("sheet3");
		
		return arrObj;
	}
	
	public static Object[][] excelDataProvider (String sheet) throws IOException
	{
		Object[][] arrObj = getExcelData("D:\\SRIRAM_K_ASSESSMENT_7\\HOME_ASSESSMENT\\src\\test\\resources\\Book1.xlsx",sheet);
		
		return arrObj;
	}
	

	private static Object[][] getExcelData(String file, String sheetName) throws IOException 
	{
		// TODO Auto-generated method stub
		String [][] data = null ;
		
		try
		{
			FileInputStream fis = new FileInputStream(file);
			XSSFWorkbook work = new XSSFWorkbook(fis);
			
			XSSFSheet sheet = work.getSheet(sheetName);
			
			XSSFRow row = sheet.getRow(0);
			
			int noOfRows = sheet.getPhysicalNumberOfRows();
			
			int noOfCols = row.getLastCellNum();
			
			Cell cell;
			
			data = new String [noOfRows-1][noOfCols];
			
			for (int i = 1 ; i<noOfRows ; i++)
			{
				for (int j = 0 ; j < noOfCols ; j++)
				{
					row = sheet.getRow(i);
					cell = row.getCell(j);
					
					data[i-1][j] = cell.getStringCellValue();
					

					
				}
			}
		}
		
		catch (Exception e)
		{
			System.out.println("The exception is : "+e.getMessage());
		}
		
		return data;
		
		
		
	}


}
