package annotation_attributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class description_attribute {

	WebDriver driver;
	
	@Test(description = "opening browser")
	public void AopenBrowser()
	{
		driver = new ChromeDriver();
		
	}
	
	@Test(description="Launching URL")
	public void BlaunchURL()
	{
		driver.get("https://www.saucedemo.com/");
	}
}
