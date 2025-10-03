package learningSelenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActiveElement {

	public static void main (String[] args) {


		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().minimize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement activeElement = driver.switchTo().activeElement();
		activeElement.sendKeys("pass" ,Keys.TAB, "password",Keys.ENTER);





	}

}
