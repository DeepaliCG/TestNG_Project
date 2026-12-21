package demoqa_Assignment_with_annotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demoqa_assignment {

	WebDriver driver ;
	
	@BeforeTest
	public void openBrowser() throws InterruptedException
	{
		System.out.println("@BeforeTest");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
	}
	
	@BeforeClass
	public void openURL() throws InterruptedException
	{
		System.out.println("@BeforeClass");
		driver.get("https://demoqa.com/");
		Thread.sleep(1000);
	}
	
	@BeforeMethod
	public void clickOnElement() throws InterruptedException
	{
		System.out.println("inside beforemethod");
		WebElement element_ele = driver.findElement(By.linkText("Elements"));
		System.out.println("webelement created");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", element_ele);
		Thread.sleep(1000);
		System.out.println("window scrolled");
		element_ele.click();
		System.out.println("element clicked");
		Thread.sleep(1000);
	}
	
	@Test(priority = 1)
	public void clickOnText() throws InterruptedException
	{
		driver.navigate().refresh();
		System.out.println("inside Text : Started");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)");
		driver.navigate().refresh();
		driver.findElement(By.className("text")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("userName")).sendKeys("Deepali");
		Thread.sleep(1000);
		driver.findElement(By.id("userEmail")).sendKeys("deepali@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("currentAddress")).sendKeys("Navi Mumbai");
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.id("permanentAddress")).sendKeys("Navi Mumbai");
		Thread.sleep(1000);
		driver.findElement(By.id("submit")).click();
		Thread.sleep(1000);
		System.out.println("inside Text : Ended");
	}
	
	@Test(priority = 2)
	public void clickOnCheckBox() throws InterruptedException
	{
		System.out.println("inside clickOnCheckBox : Started");
		driver.navigate().refresh();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-300)");
		driver.navigate().refresh();
		driver.findElement(By.xpath("//span[text()='Check Box']")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@role=\"checkbox\"]")).click();
//		Thread.sleep(1000);
	}
	
	@Test(priority=3)
	public void clickOnRadioButton() throws InterruptedException
	{
		System.out.println("inside : clickOnRadioButton");
		driver.navigate().refresh();
		Actions actions = new Actions(driver);
		actions.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		actions.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		driver.navigate().refresh();
		driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("yesRadio")).click();
		Thread.sleep(1000);
	}
	
	@Test(priority=4)
	public void clickOnLinks() throws InterruptedException
	{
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
	
	@Test(priority=5)
	public void clickOnUploadDownloadFile() throws InterruptedException
	{
		driver.navigate().refresh();
		WebElement uploadDownload_ele = driver.findElement(By.xpath("//span[text()='Upload and Download']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()",uploadDownload_ele);
		Thread.sleep(1000);
		uploadDownload_ele.click();
		
		WebElement downloadButton_ele = driver.findElement(By.id("downloadButton"));
		js.executeScript("arguments[0].scrollIntoView()",downloadButton_ele);
		Thread.sleep(1000);
		downloadButton_ele.click();
		
		driver.findElement(By.id("uploadFile")).sendKeys("E:\\data\\Desktop\\Deepali\\Testing_docs\\Testing_Pracice_Url.txt");
		Thread.sleep(1000);
	}
	
	
	@AfterMethod
	public void clickOnBackButton() throws InterruptedException
	{
		System.out.println("@AfterMethod");
		driver.navigate().back();
//		Thread.sleep(1000);
		driver.navigate().back();
//		Thread.sleep(1000);
	}
	
	@AfterClass
	public void closeAll()
	{
		System.out.println("@AfterClass");
		driver.quit();
	}
}
