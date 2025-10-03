package learningSelenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class5 {
	
	
	
	
	
	public static void main(String[] args) {
		//accept
		WebDriver driver = new ChromeDriver();
		driver.get("http://letcode.in/alert");
		driver.findElement(By.xpath("//button[@id='accept']"));
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println("Simple alert text"+ text);
		alert.accept();	
		
		driver.findElement(By.xpath("//button[@id='prompt']")).sendKeys(args);
		driver.switchTo().alert();
		alert.sendKeys("Nandhini");
		alert.accept();

		
		
		
		
		
		
		
		
		
		
	}
}
