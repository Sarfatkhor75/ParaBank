package Bank.test;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_test {
	WebDriver driver;
	  public WebDriver intializeDriver() throws IOException {
		  Properties prop=new Properties();
		  FileInputStream fis=new FileInputStream("C:\\Users\\SatyajitOjha\\Documents\\Parabank\\src\\main\\resources\\Resources\\Global.properties");
		  prop.load(fis);
		 String browser_name=  prop.getProperty("browser");
		 if(browser_name.equalsIgnoreCase("chrome")){
			 WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver(); 
		   
		 } return driver;
	  }
}
