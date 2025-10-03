package learningSelenium;





import java.time.Duration;
import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.sound.sampled.Line;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Note {






	public static void main(String[] args) {

		//		WebDriver driver = new ChromeDriver();
		//		driver.get("https://letcode.in/window");
		//		String windowhandle = driver.getWindowHandle();
		//		System.out.print("frist window"+ windowhandle);
		//		driver.findElement(By.id("home")).click();
		//		set<String> windowhandles = driver.getWindowHandles();
		//		System.out.println("windowhandles");
		//		List<String> list = new ArrayList<String>(windowhandles);
		//		driver.switchTo().window(list.get(1));
		//		System.out.println(driver.getCurrentUrl());
		//		driver.switchTo().window(list.get(0));
		//		driver.close();
		//		Set<String> windowhandles2 = driver.getWindowHandles();
		//		list.clear();
		//		list.addAll(windowhandles2);
		//		driver.switchTo().window(list.get(0));
		//		String currentUrl = driver.getCurrentUrl();
		//		System.out.println();
		//		



//		WebDriver driver = new ChromeDriver();
//		driver.get("https://letcode.in/window");
//		String windowhandle = driver.getWindowHandle();
//		System.out.println("second window"+ windowhandle);
//		driver.findElement(By.id("multi")).click();
//		Set<String> windowhandles = driver.getWindowHandles();
//		System.out.println("windowhandles");
//		List<String> list = new ArrayList<String>(windowhandles);
//		driver.switchTo().window(list.get(1));
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//
//

		
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://letcode.in/waits");
//		driver.findElement(By.id("accept")).click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30)); 
//	    Alert until = wait .until(ExpectedConditions.alertIsPresent());
//	    System.out.println(until.getText());
//	    until.accept();		
//		
//		

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/table");



		
		
		
		
		
		
		
		
		
		
	}
}