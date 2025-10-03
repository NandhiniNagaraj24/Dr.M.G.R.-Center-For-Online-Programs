package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameters {
	@Parameters({"email","pass"})
	@Test
	void main(String email,String pass) {
		System.out.println(email+" "+pass);
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("nandhini@");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("1234");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String title = driver.getTitle();
		System.out.println("title is "+title);
	}
	

}
