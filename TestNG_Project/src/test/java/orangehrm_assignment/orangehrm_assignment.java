package orangehrm_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class orangehrm_assignment {
	
	WebDriver driver;
	
	@Test(priority = 1)
	public void openBrowser()
	{
		driver = new ChromeDriver();
		
	}
	
	@Test(priority = 2)
	public void launchURL() throws InterruptedException
	{
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(1000);
	}
	
	@Test(priority = 3)
	public void login_OrangeHRM() throws InterruptedException
	{
		Thread.sleep(9000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority = 4)
	public void clickOnPIM() throws InterruptedException
	{
		Thread.sleep(9000);
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		
	}

	@Test(priority = 5)
	public void addDetails() throws InterruptedException
	{
		Thread.sleep(9000);
		driver.findElement(By.name("firstName")).sendKeys("FirstName_Test");
		driver.findElement(By.name("middleName")).sendKeys("MiddleName_Test");
		driver.findElement(By.name("lastName")).sendKeys("LastName_Test");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(1000);
		
	}
	
	@Test(priority = 6,enabled = false)
	public void adding_persinal_details() throws InterruptedException
	{

		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("FirstName_Test");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder=\"Middle Name\"]")).sendKeys("MiddleName_Test");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("LastName_Test");
		Thread.sleep(1000);	
		
	}
	
	
	
	
}
