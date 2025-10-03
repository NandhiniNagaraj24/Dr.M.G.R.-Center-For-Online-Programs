package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadandPoolSize {
	
	@Test(invocationCount = 3 ,threadPoolSize = 20000)
	public void main() {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().minimize();
		driver.get("https://letcode.in/frame");
		WebElement firstFr = driver.findElement(By.xpath("//iframe[@name='firstFr']"));
		driver.switchTo().frame("firstFr");
		driver.findElement(By.xpath("//input[@name='fname']")).sendKeys("Nandhini");
		driver.findElement(By.xpath("//input[@name='lname']")).sendKeys("N");
		driver.switchTo().frame(0);
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("[@src='frameui']"));
		driver.switchTo().frame("firstFr");
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("nagarajnandhini24@gmail.com");
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//a[@class='card-footer-item']")).click();
		driver.quit();



		
		
		
	//	(//input[@type='text'])[3] //div[@class='card-content'
		
		
		
		
		
		
		
		
		
		
	}

}
