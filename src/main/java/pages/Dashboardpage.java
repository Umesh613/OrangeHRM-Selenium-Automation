package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Dashboardpage {
	
WebDriver driver;
	
	
public Dashboardpage (WebDriver driver) {
		
		this.driver = driver;
	}
	
	
	By admin = By.xpath("//span[text()='Admin']");
	By pim = By.xpath("//span[text()='PIM']");
	By leave = By.xpath("//span[text()='Leave']");
	By time = By.xpath("//span[text()='Time']");
	By recruitment = By.xpath("//span[text()='Recruitment']");
	By info = By.xpath("//span[text()='My Info']");
	By performance = By.xpath("//span[text()='Performance']");
	By dashboard = By.xpath("//span[text()='Dashboard']");
	By directory = By.xpath("//span[text()='Directory']");
	By maintenance = By.xpath("//span[text()='Maintenance']");
	By claim = By.xpath("//span[text()='Claim']");
	By buzz = By.xpath("//span[text()='Buzz']");
	By password = By.xpath("//input[@type='password']");
	By confirm = By.xpath("//button[text()=' Confirm ']");
	By firstname = By.xpath("//input[@name='firstName']");
	By middlename = By.xpath("//input[@name='middleName']");
	By lastname = By.xpath("//input[@name='lastName']");
	By save = By.xpath("//button[@type='submit']");
	By employeeimg = By.xpath("//input[@type='file']");
	By add_EMP = By.xpath("//a[text()='Add Employee']");
	By EMP_List = By.xpath("//a[text()='Employee List']");
	By logout = By.xpath("//a[text()='Logout']");
	
	
	public boolean dashboardtext() {
		
		boolean result = driver.findElement(dashboard).isDisplayed();
		return result;
		
	}
	
	public void tabfunction() {
		
		driver.findElement(admin).click();
		driver.findElement(pim).click();
		driver.findElement(leave).click();
		driver.findElement(time).click();
		driver.findElement(recruitment).click();
		driver.findElement(info).click();
		driver.findElement(performance).click();
		driver.findElement(dashboard).click();
		driver.findElement(directory).click();
		driver.findElement(maintenance).click();
		driver.findElement(password).sendKeys("admin123");
		driver.findElement(confirm).click();
		driver.findElement(claim).click();
		driver.findElement(buzz).click();
		
	}
	
	public void add_employee(String Firstname, String Middlename, String Lastname) throws InterruptedException {
		
		
		
		
		driver.findElement(pim).click();
		driver.findElement(add_EMP).click();
		WebElement Employee_image = driver.findElement(employeeimg);
		Employee_image.sendKeys("C:\\Users\\Prabhu Vasan Bhandar\\Downloads\\istockphoto-1952747961-612x612.jpg");
		driver.findElement(firstname).sendKeys(Firstname);
		driver.findElement(middlename).sendKeys(Middlename);
		driver.findElement(lastname).sendKeys(Lastname);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(Keys.CLEAR).perform();
		act.sendKeys("86898330").perform();
		Thread.sleep(3000);
		driver.findElement(save).click();
		Thread.sleep(8000);
		
		
	}
	
//	public void personal_details () {
//		
//		List <WebElement> input = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']"));
//		input.get(3).sendKeys("DL45679010");
//		input.get(4).sendKeys("2032-10-10");
//		
//		
//		
//	}
	
	public void employee_admin (String Firstname, String username, String password) throws InterruptedException {
		
		driver.findElement(admin).click();
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		List <WebElement> role_status_tab = driver.findElements(By.xpath("//div[text()='-- Select --']"));
		role_status_tab.get(0).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ARROW_DOWN).perform();
		act.sendKeys(Keys.ENTER).perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(Firstname).perform();
		Thread.sleep(4000);
		act.sendKeys(Keys.ARROW_DOWN).perform();
		act.sendKeys(Keys.ENTER).perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(Keys.ARROW_DOWN).perform();
		act.sendKeys(Keys.ENTER).perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(username).perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(password).perform();
		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(password).perform();
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(5000);
			
	}
	
	public void logout(String username, String password) throws InterruptedException {
		
		driver.findElement(By.xpath("//p[text()='John Doe']")).click();
		driver.findElement(logout).click();
		Thread.sleep(5000);
		
		login_page lp = new login_page(driver);
		lp.login(username,password);
		Thread.sleep(4000);
				
	}
	
	public void MyInfo() throws InterruptedException {
		
		driver.findElement(info).click();
		Thread.sleep(5000);
		List <WebElement> input = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']"));
		input.get(3).sendKeys("DL45679010");
		input.get(4).sendKeys("2032-10-10");
		input.get(5).sendKeys("1996-10-10");
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(4000);
		
		
	}
	
	public void delete_emp (String username, String password) throws InterruptedException {
		
		driver.findElement(By.xpath("//p[text()='Peteri Ishwaku']")).click();
		driver.findElement(logout).click();
		Thread.sleep(5000);
		
		login_page lp = new login_page(driver);
		lp.login(username,password);
		
		driver.findElement(pim).click();
		Thread.sleep(4000);
		
		List <WebElement> Eid = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']"));
		Eid.get(1).sendKeys("86898330");
		
		driver.findElement(By.xpath("//button[text()=' Search ']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-trash']")).click();
		driver.findElement(By.xpath("//button[text()=' Yes, Delete ']")).click();
		
	}
	
		public boolean norecordtext() {
		
		boolean result = driver.findElement(By.xpath("//span[text()='No Records Found']")).isDisplayed();
		return result;
		
	}
}

