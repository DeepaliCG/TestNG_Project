package demoqa_Assignment_with_annotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class rough_work {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/links");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		WebElement link_ele = driver.findElement(By.xpath("//span[text()='Links']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()",link_ele);
		Thread.sleep(1000);
		link_ele.click();
		Thread.sleep(1000);
		
		WebElement home_ele = driver.findElement(By.linkText("Home"));
		js.executeScript("arguments[0].scrollIntoView()",home_ele );
		Thread.sleep(1000);
		home_ele.click();
		
		Set<String> child_window = driver.getWindowHandles();
		List <String> handle = new ArrayList<String>();
		handle.addAll( child_window);
		
		driver.switchTo().window(handle.get(1));
		Thread.sleep(1000);
		
		driver.switchTo().window(handle.get(0));
		Thread.sleep(1000);
		
		driver.findElement(By.id("created")).click();
		Thread.sleep(1000);
		

	}

}
