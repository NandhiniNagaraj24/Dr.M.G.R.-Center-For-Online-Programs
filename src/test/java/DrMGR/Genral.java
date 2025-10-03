package DrMGR;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Genral {
	
	

	public static void main(String[] args) throws InterruptedException  {


		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testlearn.onlineprograms.in/login");
		//driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	Thread.sleep(5000);
		//driver.switchTo().frame(0);
	
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("admin1@lms.com");
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[2]/div[2]/input")).sendKeys("1234");
	Thread.sleep(5000);	
		driver.findElement(By.xpath("//input[@id='remember-me']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@class='nav-menu-main menu-toggle hidden-xs is-active nav-link']")).click();
	Thread.sleep(5000);
		driver.findElement(By.xpath("(//li[@class='nav-item'])[20]")).click();
		
		driver.findElement(By.xpath("(//button[@type='button'])[4]")).click();
	Thread.sleep(2000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	// 1️⃣ Click the dropdown indicator
	WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("(//div[contains(@class,'select__indicator') and contains(@class,'select__dropdown-indicator')])[5]")));
	dropdown.click();

	// 2️⃣ Click the input container
	WebElement inputContainer = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("(//div[contains(@class,'select__input-container')])[5]")));
	inputContainer.click();

	// 3️⃣ Type into the input field
	WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("(//input[contains(@class,'select__input')])[5]")));
	inputField.click();
	inputField.sendKeys("General");
	inputField.sendKeys(Keys.ENTER);
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@class='form-control'])[1]")).sendKeys("Dr.M.G.R");
	driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("Nothing to say");
	driver.findElement(By.xpath("//input[@name='date']")).click();
	WebElement fc = driver.findElement(By.xpath("//input[@name='fromTime']"));
	fc.click();
	fc.sendKeys("03:57 PM");
	WebElement ec = driver.findElement(By.xpath("//input[@name='toTime']"));
	ec.click();
	ec.sendKeys("11:50 PM");
	
Thread.sleep(2000);
	driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[6]")).click();
	driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[6]")).click();
	driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[6]")).click();
	WebElement src = driver.findElement(By.xpath("(//input[@class='select__input'])[6]"));
	src.click();
	src.sendKeys("2025/Jun - 2027/May");
	src.sendKeys(Keys.ENTER);
Thread.sleep(2000);
	driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[7]")).click();
	driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[7]")).click();
	WebElement brc = driver.findElement(By.xpath("(//input[@class='select__input'])[7]"));
	brc.click();
	brc.sendKeys("MSC Statistic");
	brc.sendKeys(Keys.ENTER);
	driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[8]")).click();
	driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[8]")).click();
	WebElement drc = driver.findElement(By.xpath("(//input[@class='select__input'])[8]"));
	drc.click();
	drc.sendKeys("A");
	drc.sendKeys(Keys.ENTER);
	Thread.sleep(5000);
	
	
	
	
	//
//	driver.findElement(By.xpath("//div[@class=' css-1xc3v61-indicatorContainer']")).click();
//
//	
//	WebElement input = driver.findElement(By.xpath("//div[@class=' css-qbdosj-Input']//input"));
//	input.sendKeys("Continuity and Derivability of a real valued function");

	
//	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//	WebElement frc = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	        By.xpath("//*[@id='react-select-12-option-0']/div")
//	));
//	frc.click();
	
	//div[contains(@class,'select__option') and contains(.,'Continuity and Derivability of a real valued function')]
	
	
	
	driver.findElement(By.xpath("(//div[contains(@class,'select__dropdown-indicator')])[9]")).click();


	WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement inputBox = wait2.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("(//div[contains(@class,'select__input-container')])[9]//input")
	));
	inputBox.sendKeys("Subject Handler");

	
	WebElement option = wait2.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(@class,'select__option')][contains(.,'Subject Handler')]")
	));
	option.click();
	
	driver.findElement(By.xpath("//input[@id='choice']")).click();
	driver.findElement(By.xpath("//input[@id='isFeedback']")).click();
	
	//Thread.sleep(5000);
		
	WebElement dd= driver.findElement(By.xpath("//button[@type='submit']"));
	dd.sendKeys(Keys.ENTER);






	}

}
