package learningSelenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Class8 {
	

	//@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/drappable/)");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.switchTo().frame(0);
		WebElement find = driver.findElement(By.xpath("//div[@id='draggable'])"));
		Actions builder = new Actions(driver);
		int x = find.getLocation().getX();
		int y = find.getLocation().getY();
		builder.dragAndDropBy(find, x+50, y+70).perform();
		
		
		
		
		
	}
	
	
	


}
