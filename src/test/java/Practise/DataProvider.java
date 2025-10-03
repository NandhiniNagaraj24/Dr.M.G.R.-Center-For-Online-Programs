package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProvider {
	
	
	@org.testng.annotations.DataProvider(name = "login",indices = {1,4})
	public String[][] getmain() {
		String[][] data = new String[2][2];

		data[0][0] = "nandhini@";
		data [0][1] = "pass";
		data[1][0] = "nandhini@";
		data[1][1] = "pass";
		return data;

	}	

//@Test(dataProvider = "login")
//	public void login() {
//
//		ChromeDriver driver = new ChromeDriver();
//		driver.get("https://www.naukri.com/");
//		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nandhini@");
//		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("1234");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		String title = driver.getTitle();
//		System.out.println("title is "+title);
//	}
//


  }



