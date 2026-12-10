package com.seleniumBasic;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultiWindowHandle {
@Test

public void test() throws InterruptedException {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	
	//identify parent window
	String parentWindow = driver.getWindowHandle();
	//execute functionality which will open child window
	driver.findElement(By.xpath("//a[@aria-label='Facebook']")).click();
	//open all windows 
	Set<String> ChildWindows = driver.getWindowHandles();
	//iterate on set of child windows using switchTo()
	for(String Window: ChildWindows) {
		
		//switchto child window using switchto()
		driver.switchTo().window(Window);
		if(driver.getTitle().contains("Facebook")) {
			Thread.sleep(2000);
			driver.findElement(By.id("")).sendKeys("9853456575");
		}
		
	}
		driver.switchTo().window(parentWindow);
		driver.close();
		
		
	}
	
	
	
	
}
	