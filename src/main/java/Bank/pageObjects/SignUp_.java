package Bank.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Bank.test.Base_test;


public class SignUp_ extends Base_test {
	WebDriver driver;
//	SignUp_ signup=new SignUp_(driver);
	public SignUp_(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	private By first_name = By.id("customer.firstName");
	private By Last_name = By.id("customer.lastName");
	private By address = By.id("customer.address.street");
	private By city = By.id("customer.address.city");
	private By State = By.name("customer.address.state");
	private By zipcode = By.name("customer.address.zipCode");
	private By phone = By.id("customer.phoneNumber");
	private By ssn = By.id("customer.ssn");
	private By username = By.id("customer.username");
	private By password = By.id("customer.password");
	private By confirm = By.id("repeatedPassword");
	private By register_button=By.xpath("//input[@value='Register']");
	
	public void sign_up(String first_name, String Last_name, String address, String city,
            String State, String zipcode, String phone, String ssn,
            String username, String password, String confirm) {
		driver.findElement(this.first_name).sendKeys(first_name);
	    driver.findElement(this.Last_name).sendKeys(Last_name);
	    driver.findElement(this.address).sendKeys(address);
	    driver.findElement(this.city).sendKeys(city);
	    driver.findElement(this.State).sendKeys(State);
	    driver.findElement(this.zipcode).sendKeys(zipcode);
	    driver.findElement(this.phone).sendKeys(phone);
	    driver.findElement(this.ssn).sendKeys(ssn);
	    driver.findElement(this.username).sendKeys(username);
	    driver.findElement(this.password).sendKeys(password);
	    driver.findElement(this.confirm).sendKeys(confirm);
	    driver.findElement(this.register_button).click();
//	    return signup;
	}
}
