package com.seleniumBasic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionTest {
	
	public void Action(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

	@Test
	private void test() throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		Actions action= new Actions(driver);
		WebElement element = driver.findElement(By.className("account"));
		
//			action.moveToElement(element).perform();
//        Thread.sleep(1000);
//        
//        WebElement element1 = driver.findElement(By.id("item1"));
//        action.doubleClick(element1).perform();
//        Thread.sleep(1000);
//        
//        WebElement element2 = driver.findElement(By.id("item1"));
//        action.contextClick(element2).perform();
//        Thread.sleep(1000);
//        
//        WebElement element3 = driver.findElement(By.id("item1"));
//        action.clickAndHold(element3).perform();
//        Thread.sleep(1000);
//        
//        action.release().perform();
//        
//        WebElement source = driver.findElement(By.id("item3"));
//        WebElement target = driver.findElement(By.id("item2"));
//
//		action.dragAndDrop(source, target).perform();
//        Thread.sleep(2000);
        
        action.scrollByAmount(0, 500).perform();
        Thread.sleep(2000);
        
        action.scrollToElement(element).perform();
        Thread.sleep(2000);

        driver.quit();
		
		
	}

}
