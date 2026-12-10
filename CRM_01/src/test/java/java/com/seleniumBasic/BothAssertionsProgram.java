package com.seleniumBasic;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

public class BothAssertionsProgram {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/register");

        // Create SoftAssert object
        SoftAssert sa = new SoftAssert();

        // Generate unique email
        String email = "abq" + System.currentTimeMillis() + "@gmail.com";

        // Select Male radio button
        driver.findElement(By.xpath("//input[@type='radio' and @value='M']")).click();

        // HARD ASSERT - Verify Male radio button
        boolean maleSelected = driver.findElement(By.xpath("//input[@type='radio' and @value='M']")).isSelected();

        Assert.assertTrue(maleSelected,"Male radio button is not selected");
        Reporter("Hard Assert Passed");

        // Enter registration details
        driver.findElement(By.id("FirstName")).sendKeys("abq12");
        driver.findElement(By.id("LastName")).sendKeys("abq12");
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("abc1234");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("abc1234");

        // Click Register
        driver.findElement(By.id("register-button")).click();

        // SOFT ASSERT - Verify registration URL
        sa.assertTrue(driver.getCurrentUrl().contains("registerresult"),"Registration URL is not matching");

        // SOFT ASSERT - Verify success message
        String successMessage = driver.findElement(By.xpath("//div[@class='result']")).getText();

        sa.assertTrue(successMessage.contains("Your registration completed"),"Registration success message is not displayed");

        // Execute all Soft Assertions
        sa.assertAll();

        System.out.println("Soft Assertions Passed");

        driver.quit();
    }
}
