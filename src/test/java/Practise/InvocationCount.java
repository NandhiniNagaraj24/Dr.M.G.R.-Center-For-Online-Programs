package Practise;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount {
	
	@Test (invocationCount= 3,invocationTimeOut = 20000)
	
	public  void main() {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().minimize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement activeElement = driver.switchTo().activeElement();
		activeElement.sendKeys("pass" ,Keys.TAB, "password",Keys.ENTER);




		
		
		
		
	}

}
