package learningSelenium;

import java.io.File;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Class3 {
	
	
	
	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/button");
		TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        File dest = new File("./snaps/img1.png");
        FileHandler.copy(srcFile, dest);
       
        WebElement First = driver.findElement(By.xpath("//button[@id='home']"));
        //TakesScreenshot screenshot1 = (TakesScreenshot) driver;
        File ele1 = First.getScreenshotAs(OutputType.FILE);
        File firstsrc = new File("./snaps/img2.png");
        FileHandler.copy(ele1,firstsrc);
        //driver.quit();
        WebElement Src = driver.findElement(By.xpath("[class=\'content\']"));
        //TakesScreenshot screenshot2 = (TakesScreenshot) driver;
        File ele2 = Src.getScreenshotAs(OutputType.FILE);
        File firstsrc2 = new File("./snaps/img3.png");
        FileHandler.copy(ele2,firstsrc2);
        driver.quit();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
	}

}
