package learningSelenium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class2 {
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/edit");
		driver.findElement(By.xpath("//input[@id='fullName']")).sendKeys("Nandhini");
		driver.findElement(By.xpath("//input[@id='join']")).click();
		driver.findElement(By.xpath("//input[@id='getMe']")).getAttribute("value");
		driver.findElement(By.xpath("//input[@id='clearMe']")).getAttribute("value");
		driver.findElement(By.xpath("//input[@id='noEdit']")).isEnabled();
		driver.findElement(By.xpath("//input[@id='dontwrite']")).getAttribute("value");
		//driver.quit();
	
	}
	
	
	
	
	
	
//	
	
}
