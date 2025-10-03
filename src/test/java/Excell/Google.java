package Excell;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) throws InterruptedException {




		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().minimize();
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("redbus",Keys.ENTER);
		Thread.sleep(10000);
		List<WebElement>list = driver.findElements(By.xpath("//textarea[@title='Search']"));
		System.out.println("Searched element:");
		for(WebElement ele: list) {
			System.out.println(ele.getText());
		}
		
		
			
		
		
		
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
//		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).click();
//		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("redbus",Keys.ENTER);
//		Thread.sleep(10000);
//		driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
//		
////		List<WebElement> redbus = (List<WebElement>) driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
//		




	}	

}
