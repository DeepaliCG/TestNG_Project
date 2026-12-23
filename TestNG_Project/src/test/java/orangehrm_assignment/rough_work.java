package orangehrm_assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class rough_work {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
		Thread.sleep(6000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		Thread.sleep(6000);
		
		Thread.sleep(5000);
		Thread.sleep(6000);
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		
		Thread.sleep(6000);
		Thread.sleep(6000);
		driver.findElement(By.name("firstName")).sendKeys("FirstName_Test");
		driver.findElement(By.name("middleName")).sendKeys("MiddleName_Test");
		driver.findElement(By.name("lastName")).sendKeys("LastName_Test");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[text()=' Save ']")).click();
		Thread.sleep(1000);
		Thread.sleep(6000);
		
//		driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("876");
//		driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("456");
		Thread.sleep(1000);
		
	
	}

}
