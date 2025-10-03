package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FristClass {

@Test
	public void src()  {
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/button");
		String url = driver.getCurrentUrl();

		System.out.println("button page Url"+ url);
		//Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@id='home']")).click();
		String url1 = driver.getCurrentUrl();
		System.out.println("Home page Url"+ url1);
		driver.findElement(By.xpath("//a[@class='button is-link is-rounded is-large']")).click();
		String url2 = driver.getCurrentUrl();
		System.out.println("Return button page Url"+ url2);
		driver.navigate().back();
		System.out.println("button page"+ driver.getCurrentUrl());
		driver.navigate().refresh();
		System.out.println("G3o to home pahe"+ url);
		driver.navigate().to(url); 
		
      	
	
	}

}
