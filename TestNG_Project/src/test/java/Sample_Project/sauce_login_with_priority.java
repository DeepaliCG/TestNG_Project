package Sample_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sauce_login_with_priority {

	WebDriver driver;
	
	@Test(priority=1)
	public void openBrowser()
	{
		driver = new ChromeDriver();
	}
	
	@Test(priority=2)
	public void launchURL()
	{
		driver.get("https://www.saucedemo.com/");
	}
	
	@Test(priority=3)
	public void login()
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.id("login-button")).click();
	}
}
