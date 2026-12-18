package swag_lab_assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class swag_lab {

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
	
//	@Test(priority=4)
//	public void clickOnAlter() throws InterruptedException
//	{
//		Alert alert = driver.switchTo().alert();
//		alert.accept();
//		Thread.sleep(1000);
//	}
	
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
	
	@Test(priority=9)
	public void clickOnItem_1() throws InterruptedException
	{
		driver.findElement(By.xpath("//div[text()='Sauce Labs Fleece Jacket']")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=10)
	public void clickOnAddToCart_1() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@class=\"btn btn_primary btn_small btn_inventory\"]")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=11)
	public void clickOnCart_1() throws InterruptedException
	{
		driver.findElement(By.xpath("//span[@class=\"shopping_cart_badge\"]")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=12)
	public void clickOnRemove() throws InterruptedException
	{
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=13)
	public void clickOnCheckout() throws InterruptedException
	{
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=14)
	public void enterFirstName() throws InterruptedException
	{
		driver.findElement(By.id("first-name")).sendKeys("Deepali");
		Thread.sleep(1000);
	}
	
	@Test(priority=15)
	public void enterLastName() throws InterruptedException
	{
		driver.findElement(By.id("last-name")).sendKeys("Gaikwad");
		Thread.sleep(1000);
	}
	
	@Test(priority=16)
	public void enterPostalCode() throws InterruptedException
	{
		driver.findElement(By.id("postal-code")).sendKeys("410209");
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(1000);
	}
	
	@Test(priority=17)
	public void clickOnContinue() throws InterruptedException
	{
		driver.findElement(By.id("continue")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=18)
	public void clickOnFinish() throws InterruptedException
	{
		driver.findElement(By.id("finish")).click();
		Thread.sleep(1000);
	}
	

	@Test(priority=19)
	public void closeAllWindows()
	{
		driver.quit();
	}
	
}
