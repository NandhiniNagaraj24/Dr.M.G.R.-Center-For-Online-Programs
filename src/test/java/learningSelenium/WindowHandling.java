package learningSelenium;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {   
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/window");
		driver.manage().window().minimize();
		//Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	    String windowHandle = driver.getWindowHandle();
	    System.out.println("first window"+ windowHandle);
	    driver.findElement(By.xpath("//button[@id='home']")).click();
	    Set<String> windowHandles =  driver.getWindowHandles();
	    System.out.println("windowHandles");
	    List<String> list =  new ArrayList<String>(windowHandles);
	    driver.switchTo().window(list.get(1)); 
	    System.out.println(driver.getCurrentUrl());
	    //driver.switchTo().window(list.get(2));
	    driver.close();
	    System.out.println(driver.getCurrentUrl());
	    driver.switchTo().window(list.get(0));
	    
	    driver.close();
	    String CurrentUrl = driver.getCurrentUrl();
	    System.out.println(CurrentUrl); 
	   // driver.quit();
	   
	    
		 
	}

}
