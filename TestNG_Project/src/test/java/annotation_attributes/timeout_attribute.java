package annotation_attributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class timeout_attribute {

	WebDriver driver;
	
	@Test(priority = 1)
	public void openBrowser()
	{
		driver = new ChromeDriver();
		
	}
	
	@Test(priority = 2,timeOut = 2000)
	public void launchURL() throws InterruptedException
	{
		Thread.sleep(1000);
		driver.navigate().to("https://www.saucedemo.com");
		
		
	}
	
}
