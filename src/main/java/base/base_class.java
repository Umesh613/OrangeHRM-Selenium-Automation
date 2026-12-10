package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.login_page;

public class base_class {

	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() { 
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		login_page lp = new login_page(driver);
		lp.login("Admin","admin123");
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
	
	
}
