package com.contact;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.fileUtility.ExcelUtility;
import com.fileUtility.FileUtility;
import com.webDriverUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class CreateContactWithOrganization {
	
	public static void main(String[] args) throws Throwable {
		/*create objects*/
		FileUtility fLib= new FileUtility();
		ExcelUtility eLib= new ExcelUtility();
		JavaUtility jLib= new JavaUtility();
		WebDriverUtility wLib= new WebDriverUtility();
		
		// read common data from json file
		String BROWSER= fLib.getDataFromProperties("browser");
		String URL= fLib.getDataFromProperties("url");
		String USERNAME= fLib.getDataFromProperties("username");
		String PASSWORD= fLib.getDataFromProperties("password");
		
		//read testscript data from Excel file
		String orgName= eLib.getDataFromExcel("contact",7,2)+jLib.getRandomNumber();
		String contactLastName= eLib.getDataFromExcel("contact",7,3)+jLib.getRandomNumber();
		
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
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
		wLib.waitForPageLoad(driver);
		driver.get(URL);
		
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		driver.findElement(By.name("submitButton")).click();
		
		//find organization module
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		//4.enter all details & create new organizations
				driver.findElement(By.name("accountname")).sendKeys(orgName);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				//find organization module
				driver.findElement(By.linkText("Contacts")).click();
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				// lastname= driver.findElement(By.);
				//driver.findElement(By.name("lastname")).sendKeys(lastname);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				//7.enter all details & create new organizations
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
				//switch to child window
				wLib.switchToTabOnURL(driver,"module=Accounts");
				driver.findElement(By.name("search_text")).sendKeys(orgName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				//switch to parent window
				wLib.switchToTabOnURL(driver,"Contacts&action");
				

		
		
	}

}
