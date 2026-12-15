package Bank.test;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;

import Bank.pageObjects.SignUp_;


public class Registration extends Base_test{
//	public Registration(WebDriver driver) {
//		super(driver);
//		
//	}
     SignUp_ sign_Up=new SignUp_(driver);
	@Test
    public void signUp() throws IOException {
    	   WebDriver driver=intializeDriver();
    	   driver.get("http://parabank.parasoft.com/parabank/index.htm");
    	   driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();
    	   sign_Up.sign_up("John",
    			    "Anderson",
    			    "245 Oak Street",
    			    "New York",
    			    "NY",
    			    "10001",
    			    "202-555-0147",
    			    "000-00-0000",
    			    "john.anderson28",
    			    "Demo@John2026",
    			    "Demo@John2026");
    	   
    }
}
