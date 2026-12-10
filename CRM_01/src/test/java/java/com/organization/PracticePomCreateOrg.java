package com.organization;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreateNewOrgPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.fileUtility.ExcelUtility;
import com.fileUtility.FileUtility;
import com.webDriverUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class PracticePomCreateOrg {

	@Test
	public void practicePomCreateOrg() throws Throwable {
		// Step 1: Create utility objects
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		// Step 2: Read common application data
		String URL = fLib.getDataFromProperties("url");
		String USERNAME = fLib.getDataFromProperties("username");
		String PASSWORD = fLib.getDataFromProperties("password");

		// Step 3: Read organization test data and add a random number
		String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();

		// Step 4: Open the Excel workbook
		FileInputStream fis = new FileInputStream("C:\\Users\\Rachana\\Desktop\\data\\TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");

		// Step 5: Launch Chrome browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Step 6: Login to the application
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);

		// Step 7: Navigate to the Organizations module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// Step 8: Click the Create Organization button
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();

		// Step 9: Enter organization details and save
		CreateNewOrgPage cnop = new CreateNewOrgPage(driver);
		cnop.createOrg(orgName);

		// Step 10: Verify organization creation
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName = oip.getHeaderMsg().getText();
		Assert.assertTrue(actOrgName.contains(orgName), "Organization was not created");

		// Step 11: Search for the created organization
		hp.getOrgLink().click();
		cnp.getSearchEdt().sendKeys(orgName);
		wLib.selectOptionByText(cnp.getSearchDD(), "Organization Name");
		cnp.getSearchBtn().click();

		// Step 12: Delete the created organization
		driver.findElement(By.xpath("//a[text()='" + orgName+ "']/../../td[8]/a[text()='del']")).click();
		driver.switchTo().alert().accept();

		// Step 13: Logout and close resources
		hp.logout();
		driver.quit();
		wb.close();
		fis.close();
	}
}