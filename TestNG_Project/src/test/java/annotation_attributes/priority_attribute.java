package annotation_attributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class priority_attribute {

	WebDriver driver;
	
	@Test(priority = 1,description = "opening chrome browser")
	public void openBrowser()
	{
		driver = new ChromeDriver();
		
	}
	
	@Test(priority = 2,description = "Launching URL")
	public void launchURL()
	{
		driver.navigate().to("https://www.saucedemo.com");
	}
}
