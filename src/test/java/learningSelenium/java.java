package learningSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class java {
	
		public static void main(String[] args ) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.google.com/");
			driver.manage().window();
			String url = driver.getCurrentUrl();
			System.out.println("frist page "+url);
			Thread .sleep(8000);
			driver.findElement(By.xpath("/html/body/div[4]/div/div/div/div/div/div[2]/div/promo-button-text[1]")).click();
			driver.findElement(By.xpath("(//input[@class=\"RNmpXc\"])[2]")).click();
			String url2 = driver.getCurrentUrl();
			System.out.println("next page url"+url2);
            driver.findElement(By.xpath("(//div[@class='glue-header__logo'])[2]")).click();
			String url3 = driver.getCurrentUrl();
			System.out.println("click on the next page"+url3);
			
			
			
			
//		
//			WebDriver driver = new ChromeDriver();
//         	driver.get("https://letcode.in/button");
//         	String url = driver.getCurrentUrl();
//		    System.out.println("button page "+url);			
//		    Thread .sleep(2000);
//		    driver.findElement(By.xpath("//button[@id='home']")).click();
//		    String url2 = driver.getCurrentUrl();
//		    System.out.println("home page"+url2);
//		    driver.findElement(By.xpath("//a[@class='button is-link is-rounded is-large']")).click();
//		    String url3 = driver.getCurrentUrl();
//		    System.out.println("go to the next page"+url3);
		
		
	}
	
	
	
	

}
