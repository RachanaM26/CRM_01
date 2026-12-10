package com.seleniumBasic;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {



	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//get excel path location & java object of physical excel file
		FileInputStream fis= new FileInputStream("/SeleniumTraining/src/test/resources/TestData.xlsx");
		//open workbook in read mode
		Workbook wb= WorkbookFactory.create(fis);
		//get control of sheet
		Sheet sh= wb.getSheet("Sheet1");
		Row row = sh.getRow(0);
		Cell cel = row.getCell(2);
		System.out.println();
		
		
		
	}
	
}
