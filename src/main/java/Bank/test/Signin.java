package Bank.test;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Signin extends Base_test {
	  
	    

	@Test(description = "testing login functionality", priority = 1, groups = { "smoke" })
	public void sign_in() throws IOException {
		String title = "ParaBank | Accounts Overview";
		WebDriver driver=intializeDriver();
		driver.get("http://parabank.parasoft.com/parabank/index.htm");
		WebElement username = driver.findElement(By.xpath("//b[text()='Username']/following::input[1]"));
		username.sendKeys("john.anderson28");
		WebElement password = driver.findElement(By.xpath("//b[text()='Password']/following::input[1]"));
		password.sendKeys("Demo@John2026");
		WebElement submitbtn = driver.findElement(By.xpath("//input[@type='submit']"));
		submitbtn.click();
		Assert.assertEquals(driver.getTitle(), title);
	}

	@Test(dependsOnMethods = { "sign_in" }, enabled = true)
	public void open_New_Account() {
		WebElement open_new_ac = driver.findElement(By.xpath("//a[contains(text(),'Open New Account')]"));
		open_new_ac.click();
	}

}
