package annotation_attributes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class enabled_attribute {

	WebDriver driver;
	
	@Test(priority = 1)
	public void openBrowser()
	{
		driver = new ChromeDriver();
		
	}
	
	@Test(priority = 2)
	public void launchURL()
	{
		driver.get("https://www.saucedemo.com");
	}
	
	//enabled=false -- test case will not be executing
	@Test(dependsOnMethods= {"openBrowser","launchURL"},enabled = false)
	public void login() throws InterruptedException
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		Thread.sleep(1000);
		
	}
}
