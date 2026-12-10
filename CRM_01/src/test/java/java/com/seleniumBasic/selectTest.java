package com.seleniumBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class selectTest {
	@Test
	public void test() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		Thread.sleep(2000);
		//identify webelements
		WebElement state = driver.findElement(By.id("state"));
		//create object for select class and pass webelement in constructor
	    Select objsel = new Select(state);
		objsel.selectByVisibleText("NCR");
		objsel.selectByValue("Uttar Pradesh");
		objsel.selectByIndex(3);
		
		
		Thread.sleep(2000);

        objsel.deselectByVisibleText("NCR");
        objsel.deselectByIndex(3);
        objsel.deselectByValue("Uttar Pradesh");
        Thread.sleep(2000);
        
        Reporter.log(state.isEnabled(), true);
        Reporter.log(objsel.isMultiple(),true);
        
        driver.quit();
	}

}
