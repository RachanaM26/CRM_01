package com.seleniumBasic;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class TakesScreenshots {
@Test

private void pub() throws InterruptedException, IOException {
	// TODO Auto-generated method stub

	WebDriver driver= new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	
//	//typecast 
//	TakesScreenshots ts= (TakesScreenshots)driver;
//	 File src = ts.getScreenshotAs(OutputType.FILE);//temporary loc
//	//destination
//	 File dest= new File("./Screenshots/HomePage.png");
//	 FileHandler.copy(src, dest);
//	// driver.close();
//	 
	 WebElement searchtxt= driver.findElement(By.id("small-searchterms"));
	 searchtxt.sendKeys("mobile");
	 
	 //typecast
	 TakesScreenshot ts1= (TakesScreenshot)driver;
	 File src = searchtxt.getScreenshotAs(OutputType.FILE);
	 File dest = new File("./Screenshots/Searchfld.png");
	 FileHandler.copy(src, dest);
	 
	 
	
}
	
}
