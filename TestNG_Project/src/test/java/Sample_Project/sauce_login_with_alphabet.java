package Sample_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sauce_login_with_alphabet {

	WebDriver driver;
	
	@Test
	public void AopenBrowser()
	{
		driver = new ChromeDriver();
	}
	
	@Test
	public void BlaunchURL()
	{
		driver.get("https://www.saucedemo.com/");
	}
	
	@Test
	public void Clogin()
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.id("login-button")).click();
	}
}
