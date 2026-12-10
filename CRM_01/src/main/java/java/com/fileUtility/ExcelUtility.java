package com.fileUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String SheetName, int rownum, int celnum) throws Throwable {
		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		String data= wb.getSheet(SheetName).getRow(rownum).getCell(celnum).getStringCellValue();
		return data;
	}
	public int getRowCount(String SheetName) throws Throwable  {

		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		int rowCount= wb.getSheet(SheetName).getLastRowNum();
		return rowCount ;
	}
	
	public int getColumnCount(String SheetName) throws Throwable {
		
		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		int colCount= wb.getSheet(SheetName).getLastColumnNum();
		return colCount ;
	}
	
	public void setDataIntoExcel(String SheetName,int rowNum,int celNum, String data) throws Throwable {

		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		 wb.getSheet(SheetName).getRow(rowNum).createCell(celNum);
		 FileOutputStream fos= new FileOutputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		 wb.write(fos);
		 wb.close();
	}
	}

