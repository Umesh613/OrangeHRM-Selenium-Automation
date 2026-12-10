package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class login_page {
	
	WebDriver driver;
	
	public login_page (WebDriver driver) {
		
		this.driver = driver;
	}

	By user = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By login = By.xpath("//button[@type='submit']");
	By forgetpassword = By.xpath("//p[text()='Forgot your password? ']");
	By linkedln = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[1]/a[1]/svg/g/path");
	By facebook = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[1]/a[2]/svg/g/path");
	By twitter = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[1]/a[3]/svg/g/path");
	By youtube = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[1]/a[4]/svg");
	
	public void login (String username, String enterpassword) {
		driver.findElement(user).sendKeys(username);
		driver.findElement(password).sendKeys(enterpassword);
		driver.findElement(login).click();
		
	}
	
	public void invalid_login (String username, String enterpassword) throws InterruptedException {
		
		driver.findElement(user).sendKeys(username);
		driver.findElement(password).sendKeys(enterpassword);
		driver.findElement(login).click();
		Assert.assertEquals(invalid_text(), true);
		Thread.sleep(3000);
		driver.findElement(forgetpassword).click();
		Thread.sleep(3000);
		Assert.assertEquals(Reset_text(), true);
		
	}
	
	public boolean invalid_text() {
		
		boolean result = driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed();
		return result;

	}
	
	public boolean Reset_text() {
		
		boolean result = driver.findElement(By.xpath("//h6[text()='Reset Password']")).isDisplayed();
		return result;

	}
	
	
}
