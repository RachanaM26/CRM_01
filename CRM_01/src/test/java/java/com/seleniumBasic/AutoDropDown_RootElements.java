package com.seleniumBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutoDropDown_RootElements {
	
	@Test
	public void test() throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
//		driver.findElement(By.id("small-searchterms")).sendKeys("compu");
//		Thread.sleep(2000);
//		
//		//driver.findElement(By.xpath("//a[contains(text(),'Build your own computer']")).click();
//		driver.findElement(By.xpath("//a[contains(text(),'Build your own computer')]")).click();
		driver.findElement(By.name("lilxh_ header-form-search")).sendKeys("puma");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'in Men’s Casual Shoes')])")).click();
		
	}

}
