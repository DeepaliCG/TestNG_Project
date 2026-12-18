package Sample_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class rough_work {

	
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
		driver.manage().window().maximize();
	}
	
	@Test(priority=3)
	public void login() throws InterruptedException
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		Thread.sleep(1000);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=5)
	public void clickOnItem() throws InterruptedException
	{
		driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
		Thread.sleep(1000);
		
	}
	
	@Test(priority=6)
	public void addToCart() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@class='btn btn_primary btn_small btn_inventory']")).click();
		Thread.sleep(1000);
		
	}
	
	
	@Test(priority=7)
	public void clickOnCart() throws InterruptedException
	{
		driver.findElement(By.xpath("//span[@data-test=\"shopping-cart-badge\"]")).click();
		Thread.sleep(1000);
	}
	

	@Test(priority=8)
	public void clickOnContinueShopping() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@id=\"continue-shopping\"]")).click();
		Thread.sleep(null);
	}
	
}
