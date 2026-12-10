package com.seleniumBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Iframe {

	
	@Test
	
	private void test() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//WebElement firstFrame = driver.findElement(By.xpath("//iframe[1]"));
		
		
		driver.switchTo().frame(driver.findElement(By.id("email")));
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com",Keys.TAB,"Admin@1234",Keys.TAB,"Admin@1234");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		
		
		Thread.sleep(2000);
		driver.switchTo().frame("//iframe[@class='w-full h-96']");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com",Keys.TAB,"Admin@gmail.com",Keys.TAB,"Admin@gmail.com");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		
		
	}
}
