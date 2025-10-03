package learningSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class6 {




	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().minimize();
		driver.get("https://letcode.in/frame");
		WebElement firstFr = driver.findElement(By.xpath("//iframe[@name='firstFr']"));
		driver.switchTo().frame("firstFr");
		driver.findElement(By.xpath("//input[@name='fname']")).sendKeys("Nandhini");
		driver.findElement(By.xpath("//input[@name='lname']")).sendKeys("N");
		driver.switchTo().frame(0);
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("[@src='frameui']"));
		driver.switchTo().frame("ele");
		driver.findElement(By.xpath("//div[@class='card-content']")).sendKeys("nagarajnandhini24@gmail.com");
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//a[@class='card-footer-item']")).click();






 



	}

}
