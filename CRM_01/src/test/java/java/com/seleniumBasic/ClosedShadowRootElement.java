package com.seleniumBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.testng.annotations.Test;

public class ClosedShadowRootElement {
	
	@Test
	
	public void test() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//login attached text
		driver.findElement(By.xpath("//h1[text()='Login']")).click();
		Action ac= new Action(driver);
		ac.sendKeys(Keys.TAB).perform();
			Thread.sleep(2000);
			ac.sendKeys("Rachana").perform();
			
			ac.sendKeys(Keys.TAB).perform();
			Thread.sleep(2000);
			ac.sendKeys("1234").perform();
			
			
			
			
			
		
		
		
		
		
		
		
	}

}
