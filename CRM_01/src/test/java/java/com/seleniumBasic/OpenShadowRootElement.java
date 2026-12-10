	package com.seleniumBasic;

	import org.openqa.selenium.By;
	import org.openqa.selenium.SearchContext;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class OpenShadowRootElement {
		
		@Test
		private void test() throws InterruptedException {
			// TODO Auto-generated method stub
			WebDriver driver= new ChromeDriver();
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			driver.manage().window().maximize();
			
		driver.findElement(By.xpath("//input[@Type='text']")).click();
		driver.findElement(By.xpath("//section[contains(text(),'Shadow')")).click();
		driver.findElement(By.xpath("//section[contains(text(),'Shadow ')])[2]")).click();
		Thread.sleep(2000);
		
		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		shadow_host.findElement(By.cssSelector("input[Type='text']")).sendKeys("Rachana");
		
		SearchContext shadow_pwd = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		shadow_pwd.findElement(By.xpath("input[Type='text']")).sendKeys("1234");
		
		
		}

	}
