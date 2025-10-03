package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataUtill extends DataProvider {
	@Test(dataProvider = "getData" ,dataProviderClass = DataProvider.class)
	public void login() {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nandhini@");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("1234");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String title = driver.getTitle();
		System.out.println("title is "+title);
	}



}
