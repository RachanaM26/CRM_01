package com.seleniumBasic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FindElementMethods {
	
	@Test
	public void test() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//take radio button
		List<WebElement> rdobtn = driver.findElements(By.xpath("//input[@type='radio']"));
		//iterate
		for(WebElement element: rdobtn ) {
			Thread.sleep(2000);
			element.click();
			System.out.println(element.isSelected());
			
		}
		
		driver.findElement(By.id("small-searchterms")).sendKeys("mobile");
		//driver.close();
		driver.findElement(By.id("small-searchterms")).clear();
		driver.findElement(By.id("small-searchterms")).sendKeys("boost");
		Thread.sleep(2000);
		//List<WebElement> links = driver.findElements(By.xpath(""));
		
		
		
	}

}
