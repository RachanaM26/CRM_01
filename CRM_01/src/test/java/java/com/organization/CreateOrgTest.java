package com.organization;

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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CreateOrgTest {
	
	@Test
	
	public void createorgtest() throws IOException {
		//read common data from Json file
		//JSONparser parser = new JSONParser();
		//read data from property file
		FileInputStream fis= new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\commondata.properties");
		//get java object of physical file
		Properties pobj= new Properties();
		pobj.load(fis);
		
		String BROWSER= pobj.getProperty("browser");
		String URL= pobj.getProperty("url");
		String USERNAME= pobj.getProperty("username");
		String PASSWORD= pobj.getProperty("password");
		
		//generate random number
		Random rndom= new Random();
		int randomint= rndom.nextInt(1000);
		
		//read testscript data from excel file
		FileInputStream fis1= new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("org");
		//Row row= sh.getRow(1);
		//String orgName= row.getCell(2).toString()+randomint;
		//String industry= row.getCell(3).toString();
		Row row= sh.getRow(6);
		String type= row.getCell(2).toString();
		String phoneNumber= row.getCell(3).toString();
		wb.close();
		
		WebDriver driver= new ChromeDriver();
		

		driver.manage().window().maximize();
		
		//1.login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50000));
		driver.get(URL);
		
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		driver.findElement(By.name("submitButton")).click();
		
		//2.navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		//3. click on "create organization " button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		//4.enter all details & create new organizations
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		
		/*
		 * WebElement wbsele1 = driver.findElement(By.name("industry")); Select sc= new
		 * Select(wbsele1); sc.selectByContainsVisibleText(industry);
		 * 
		 * WebElement wbsele2 = driver.findElement(By.name("accounttype")); Select sc1=
		 * new Select(wbsele2); sc1.selectByContainsVisibleText(type);
		 */
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		driver.findElement(By.id("phone")).sendKeys(phoneNumber);//before verifying make the number to string in excel itself by ', as getCellValue wont work
		//verify industry and type info
		/*
		 * String actIndustries =
		 * driver.findElement(By.id("dtlview_Industry")).getText();
		 * if(actIndustries.equals(industry)) { System.out.println("created:pass");
		 * }else { System.out.println("not created: fail"); }
		 * 
		 * String actType = driver.findElement(By.id("accounttype")).getText();
		 * if(actType.equals(type)) { System.out.println("created:pass"); }
		 *//*
			 * else { System.out.println("not created: fail"); }
			 */
		//to 
		
		//commenting so other textfields can be tested. below lines for no 4.
		//verify hearder msg expected result
		/*
		 * String headerInfo =
		 * driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		 * if(headerInfo.contains(orgName)) { System.out.println("created:pass"); }else
		 * { System.out.println("not created: fail"); }
		 * 
		 * //verify header orgName info expected result String actOrgNameInfo =
		 * driver.findElement(By.id("dtlview_Organization Name")).getText();
		 * if(actOrgNameInfo.equals(orgName)) { System.out.println("created:pass");
		 * }else { System.out.println("not created: fail"); }
		 */
		
		
		//5. logout
		driver.quit();
		
		
		

	}

}
