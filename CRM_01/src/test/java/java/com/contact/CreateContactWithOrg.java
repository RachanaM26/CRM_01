package com.contact;

import java.io.FileInputStream;
import java.sql.Driver;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactWithOrg {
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
	//1 navigate to url, login to app
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
	driver.get(URL);
	
	driver.findElement(By.name("username")).sendKeys(USERNAME);
	driver.findElement(By.name("password")).sendKeys(PASSWORD);
	driver.findElement(By.name("submitButton")).click();
	
	//5.navigate to organization module
			driver.findElement(By.linkText("Organizations")).click();
			
			//6. click on "create organization " button
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			//7.enter all details & create new organizations
			driver.findElement(By.name("lastname")).sendKeys(contactLastName);
			driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
			//switch to child window
			Set<String> set= driver.getWindowHandle();
			Iterator<String> it= set.iterator();
			while(it.hasNext()) {
				String windowID= it.next();
				driver.switchTo().window(windowID);
				String acturl= driver.getCurrentUrl();
				if(acturl.contains("module=Accounts")) {
					break;
				}
			}
			driver.findElement(By.name("search_text")).sendKeys(orgName);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
			
			//switch to parent window
			Set<String> set1= driver.getWindowHandle();
			Iterator<String> it1= set.iterator();
			while(it1.hasNext()) {
				String windowID= it1.next();
				driver.switchTo().window(windowID);
				String acturl= driver.getCurrentUrl();
				if(acturl.contains("Contacts&action")) {
					break;
				}
			}
			
			
			
			
			
	

}
