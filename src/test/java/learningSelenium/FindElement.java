package learningSelenium;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FindElement {
	// @Test(invocationCount = 3,invocationTimeOut = 20000)
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/edit");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		List<WebElement> label = driver.findElements(By.xpath("//label[@class='label']"));
		WebElement string = label.get(label.size() - 1);

		System.out.println("string" + string.getText());
		int size = label.size();
		if (size == -1) {
			System.out.println("true");

		} else
			System.out.println("false");
		for (WebElement labels : label) {

			System.out.println("lable");

		}

		driver.quit();

	}

}
