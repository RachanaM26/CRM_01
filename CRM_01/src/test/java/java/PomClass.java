import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class PomClass {
	public class ObjectRepository {
	    protected WebDriver driver;

	    public ObjectRepository(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	}


}
