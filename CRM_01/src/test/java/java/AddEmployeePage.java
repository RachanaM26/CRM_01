import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class AddEmployeePage {
		WebDriver driver;
		public void addEmployeePage(WebDriver driver) {
			this.driver=driver;
//			driver.manage().window().maximize();
//			driver.get("http://49.249.29.4:8091/dashboard/users");
			PageFactory.initElements(driver,this);
//			WebElement ele= driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		}
		
		@FindBy(name="Name")
		private WebElement nameTextField;
		
		@FindBy(xpath="//input[@type='submit']")
		private WebElement addbtn;

		public WebElement getNameTextField() {
			return nameTextField;
		}

		public WebElement getAddbtn() {
			return addbtn;
		}
}