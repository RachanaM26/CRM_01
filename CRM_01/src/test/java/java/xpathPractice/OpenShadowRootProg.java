package xpathPractice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OpenShadowRootProg {
	
	public class CliniqueTest {

	    @Test
	    public void verifyBagIcon() throws IOException {

	        // Launch browser
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // Open Clinique website
	        driver.get("https://www.clinique.com/");

	        // Locate Shadow Host
	        WebElement shadowHost = driver.findElement(By.cssSelector(" "));

	        // Access Open Shadow Root
	        SearchContext shadowRoot = shadowHost.getShadowRoot();

	        // Locate Bag icon inside Shadow Root
	       // WebElement bagIcon = shadowRoot.findElement(By.cssSelector(" "));
	        driver.quit();
	    }
	}

} 
