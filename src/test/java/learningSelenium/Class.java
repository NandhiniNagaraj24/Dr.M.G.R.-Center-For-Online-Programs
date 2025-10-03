package learningSelenium;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.apache.commons.io.FileUtils;

public class Class {



	public static void main(String[] args) throws InterruptedException, IOException  {


//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.naukri.com/");
//		String url = driver.getCurrentUrl();
//		Thread.sleep(3000);
//		System.out.println("frist page"+ url);
//		driver.findElement(By.xpath("(//span[@class='industry-card '])[4]")).click();
//		String url2 = driver.getCurrentUrl();
//		System.out.println("next page"+ url2);
//		Thread.sleep(3000);
//		driver.navigate().back();
//		System.out.println("frist page"+driver.getCurrentUrl());
//		driver.navigate().refresh();
//		System.out.println("next page"+url);
//		driver.navigate().to("https://www.naukri.com");
//		//driver.quit();
//		
		
		
//		WebDriver driver = new ChromeDriver();
//     	driver.get("https://www.amazon.in");
//     	WebElement ele = driver.findElement(By.id("a-price-whole"));
//     	Point point = ele.getLocation();
//     	int x =point.getX();
//     	int y = point.getY();
//     	System.out.println("x="+x+"y="+y);
//		
//		
		WebDriver driver = new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File("snap.img.png");

        FileUtils.copyFile(srcFile, destFile);
        WebElement drc = driver.findElement(By.className("uiU-ZX"));
        srcFile = drc.getScreenshotAs(OutputType.FILE);
        destFile = new File("snap.img1.png");
        driver.quit();
    	
    	
    	
		
		
		
		
		
		
		



	}

}
