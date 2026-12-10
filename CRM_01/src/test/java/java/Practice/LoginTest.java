package Practice;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class LoginTest {

	    @DataProvider(name = "loginData")
	    public Object[][] getData() {

	        return new Object[][] {
	            {"Admin", "admin123"},
	            {"User", "user123"},
	            {"Manager", "manager123"}
	        };
	    }

	    @Test(dataProvider = "loginData")
	    public void loginTest(String username, String password) {

	        System.out.println("Username: " + username);
	        System.out.println("Password: " + password);
	    }
	}


