package Practise;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Practic1 {
	@Test (invocationCount = 3,invocationTimeOut = 50000)
	public static void main (String[] args) throws InterruptedException {
		
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.naukri.com/");
//		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nandhini@");
//		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("1234");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		driver.quit();
//		
		// Accept and dismiss
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.leafground.com/alert.xhtml");
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());

		Alert src = driver.switchTo().alert();
		String text = src.getText();
		System.out.println("simple alert text"+text);
		src.accept();
		driver.quit();
		
		//Prompt

		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://www.leafground.com/alert.xhtml");
		driver1.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[6]")).click();
		WebDriverWait wait1 = new WebDriverWait(driver1, Duration.ofSeconds(5));
		Alert alert = driver1.switchTo().alert();
		alert.sendKeys("Hi nandhini");
		System.out.println("aler.gettext:");
		alert.accept();
		String name = driver1.findElement(By.id("nandhini")).getText();
		System.out.println("name");
		driver.quit();
		
		
		//Driver Navigation
		WebDriver driver2 = new ChromeDriver();
		driver.get("https://www.leafground.com/button.xhtml");
		String Url = driver.getCurrentUrl();
	    System.out.println("Home page Url");
	    Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[7]")).click();
	
		
		//Drag And Drop
		WebDriver driver3 = new ChromeDriver();
		driver.get("https://www.leafground.com/drag.xhtml");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.switchTo().frame(0);
		WebElement src1 = driver.findElement(By.xpath("//div[@id='form:drag']"));
		WebElement trc = driver.findElement(By.xpath("//div[@id='form:drop']"));
		Actions builder = new Actions(driver);
		builder.dragAndDrop(src1, trc).perform();
		
		
		//list
		WebDriver driver4 = new ChromeDriver();
		driver.get("https://www.leafground.com/select.xhtml");
		List<String> list = new ArrayList<String>();
		list.add("Customers");
		list.add("oders");
		list.add("Shipments");
		list.add("Profile");
		boolean empty = list.isEmpty();
		System.out.println("is empty:"+ empty);
		list.clear();
		System.out.println("list.clear :is empty"+ list.isEmpty());

		
		
		
		
		
	}
	
	
	
	
	

}
