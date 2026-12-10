package com.crm.comcast.baseTest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.databaseUtility.DatabaseUtility;
import com.fileUtility.ExcelUtility;
import com.fileUtility.FileUtility;
import com.webDriverUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;
import com.genericLibraries.ListenerImplementationClass;

public class BaseClass {
	/*create objects*/
	public ExcelUtility eLib= new ExcelUtility();
	public JavaUtility jLib= new JavaUtility();
	public WebDriverUtility wLib= new WebDriverUtility();
	public DatabaseUtility dbLib= new DatabaseUtility();
	public FileUtility fLib= new FileUtility();
	public WebDriver driver= null;
	
	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void configBS() throws SQLException{
		System.out.println("Connect to DB, Report config");
		dbLib.getDatabaseConnection();
	}

	@Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void configBC(String browser) throws Throwable {

	    System.out.println("launch browser");

	    if(browser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	    }
	    else if(browser.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	    }
	    else if(browser.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	    }
	    else {
	        throw new IllegalArgumentException("Invalid browser: " + browser);
	    }
	    ListenerImplementationClass.sdriver.set(driver);
	}

	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("Login");
		String URL = fLib.getDataFromProperties("url");
		String USERNAME = fLib.getDataFromProperties("username");
		String PASSWORD = fLib.getDataFromProperties("password");
		LoginPage lp= new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
	}

	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void configAm() {
		System.out.println("Logout");
		HomePage hp= new HomePage(driver);
		hp.logout();
	}

	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAC() {
		// close browser
		driver.quit();
		ListenerImplementationClass.sdriver.remove();
	}

	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void configAS() throws SQLException {
		System.out.println("Close DB, Report backup");
		dbLib.CloseDatabaseConnection();
	}

}