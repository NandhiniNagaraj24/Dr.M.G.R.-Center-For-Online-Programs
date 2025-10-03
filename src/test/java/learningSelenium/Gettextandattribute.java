package learningSelenium;

import java.util.concurrent.TimeUnit; 


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gettextandattribute {
	  
	
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/edit");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//get text
		WebElement drive = driver.findElement(By.xpath("//h1['h1']"));
		String text1 = drive.getText();
		System.out.println("text1");
		WebElement drive1 = driver.findElement(By.xpath("//div[@class='card-content']"));
		String text2 = drive1.getText();
		System.out.println("text2");
		driver.close();
		
		
		
		
		
		
	}

}
