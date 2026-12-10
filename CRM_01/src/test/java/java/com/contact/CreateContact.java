package com.contact;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.comcast.baseTest.BaseClass;

public class CreateContact extends BaseClass {

	@Test
	private void createContact(CharSequence lastname) throws IOException {
		FileInputStream fis= new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\commondata.properties");
		Properties pobj= new Properties();
		pobj.load(fis);
		
		String BROWSER= pobj.getProperty("browser");
		String URL= pobj.getProperty("url");
		String USERNAME= pobj.getProperty("username");
		String PASSWORD= pobj.getProperty("password");
		
		Random rndom= new Random();
		int randomint= rndom.nextInt(1000);
		FileInputStream fis1= new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("contact");
		
		Row row= sh.getRow(6);
		String type= row.getCell(2).toString();
		String phoneNumber= row.getCell(3).toString()+randomint;
		wb.close();
		
		WebDriver driver= null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("firefox")){
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else{
			driver=new ChromeDriver();
		}
		//2 navigate to url, login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
		driver.get(URL);
		
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		driver.findElement(By.name("submitButton")).click();
		
		//find organization module
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//verify header phone number ifo expected result
		String actLastnm= driver.findElement(By.name("lastname")).getText();
		if(actLastnm.equals(lastname)) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
		
		

	}
}
