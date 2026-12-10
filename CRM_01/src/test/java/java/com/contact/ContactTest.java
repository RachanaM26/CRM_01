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
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
	@Listeners(genericLibraries.ListenerImplementationClass.class)
	public class ContactTest {

		@Test
		public void createContact() throws IOException { // 1. Changed to public, removed parameter
			FileInputStream fis = new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\commondata.properties");
			Properties pobj = new Properties();
			pobj.load(fis);
			
			String BROWSER = pobj.getProperty("browser");
			String URL = pobj.getProperty("url");
			String USERNAME = pobj.getProperty("username");
			String PASSWORD = pobj.getProperty("password");
			
			Random rndom = new Random();
			int randomint = rndom.nextInt(1000);
			FileInputStream fis1 = new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\TestScriptData.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			Sheet sh = wb.getSheet("contact");
			
			Row row = sh.getRow(6);
			String type = row.getCell(2).toString();
			String phoneNumber = row.getCell(3).toString() + randomint;
			
			// 2. Fetch the lastname directly from the Excel row (e.g., column index 4)
			String lastname = row.getCell(4).toString() + randomint; 
			wb.close();
			
			WebDriver driver = null;
			if(BROWSER.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if(BROWSER.equalsIgnoreCase("firefox")){
				driver = new FirefoxDriver();
			} else if(BROWSER.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			} else {
				driver = new ChromeDriver();
			}
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // 3. Lowered explicit wait value
			driver.get(URL);
			
			driver.findElement(By.name("username")).sendKeys(USERNAME);
			driver.findElement(By.name("password")).sendKeys(PASSWORD);
			driver.findElement(By.name("submitButton")).click();
			
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			
			driver.findElement(By.name("lastname")).sendKeys(lastname);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
			// 4. Verify text format (using exact text check from visual UI element rather than input field)
			String actHeader = driver.findElement(By.className("dvHeaderText")).getText(); 
			if(actHeader.contains(lastname)) {
				System.out.println("pass");
			} else {
				System.out.println("fail");
			}
			
			driver.quit(); // 5. Always close the browser session at the end
		}
	}

