package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.base_class;
import pages.Dashboardpage;
import pages.login_page;

public class login_test {
	
	WebDriver driver;
	@BeforeMethod
	@Parameters("browser")
	void setup(String browser) {
		
		switch (browser) {
		case "chrome":
		driver = new ChromeDriver();
		break;
		
		case "firefox":
			driver = new FirefoxDriver();
			break;
		
		case "edge":
			driver = new EdgeDriver();
			break;
		}
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
	}
	@Test (priority=1)
	public void logintest() {
		
		login_page lp = new login_page(driver);
		lp.login("Admin","admin123");
		
		Dashboardpage dp = new Dashboardpage(driver);
		Assert.assertEquals(dp.dashboardtext(),true);
		
	}
	@Test (priority=2)
	public void invalid_login() throws InterruptedException {
		login_page lp = new login_page(driver);
		lp.invalid_login("Umeah123","Uk@12345");
		
	}
   @AfterMethod
   void close() {
	driver.close();
	}
}
