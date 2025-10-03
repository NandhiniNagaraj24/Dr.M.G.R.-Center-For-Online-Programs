package DrMGR;

import java.time.Duration;


import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.swing.text.StyledEditorKit.ForegroundAction;

//import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v117.input.Input.EmulateTouchFromMouseEventType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Etutorial {





	public static void main(String[] args) throws InterruptedException  {


		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testlearn.onlineprograms.in/login");
		//driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	Thread.sleep(1000);
		//driver.switchTo().frame(0);
	
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("admin1@lms.com");
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[2]/div[2]/input")).sendKeys("1234");
	Thread.sleep(1000);	
		driver.findElement(By.xpath("//input[@id='remember-me']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@class='nav-menu-main menu-toggle hidden-xs is-active nav-link']")).click();
	Thread.sleep(4000);
		driver.findElement(By.xpath("(//li[@class='nav-item'])[20]")).click();
		
		driver.findElement(By.xpath("(//button[@type='button'])[4]")).click();
	Thread.sleep(2000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	// 1️⃣ Click the dropdown indicator
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[1]")));
		dropdown.click();


	// 2️⃣ Click the input container
	WebElement inputContainer = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[1]")));
	inputContainer.click();

	// 3️⃣ Type into the input field
	WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("(//input[contains(@class,'select__input')])[1]")));
	inputField.click();
	inputField.sendKeys("Subject");
	inputField.sendKeys(Keys.ENTER);

//		driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[5]")).click();	
//		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[5]")).click();
//		WebElement drice = driver.findElement(By.xpath("(//input[@class='select__input'])[5]"));
//		drice.click();
//		drice.sendKeys("Subject");
//		drice.sendKeys(Keys.ENTER);
	Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@class='form-control'])[1]")).sendKeys("Dr.M.G.R");
		driver.findElement(By.xpath("//textarea[@class='form-control']")).sendKeys("Nothing to say");
		driver.findElement(By.xpath("//input[@name='date']")).click();
		WebElement fc = driver.findElement(By.xpath("//input[@name='fromTime']"));
		fc.click();
		fc.sendKeys("06:04 PM");
		WebElement ec = driver.findElement(By.xpath("//input[@name='toTime']"));
		ec.click();
		ec.sendKeys("11:50 PM");
		
	Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='react-datepicker__input-container'])[2]")).click();
		driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[2]")).click();
		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[2]")).click();
		WebElement src = driver.findElement(By.xpath("(//input[@class='select__input'])[2]"));
		src.click();
		src.sendKeys("2023/Jul - 2025/Jul");
		src.sendKeys(Keys.ENTER);
	Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[3]")).click();
		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[3]")).click();
		WebElement brc = driver.findElement(By.xpath("(//input[@class='select__input'])[3]"));
		brc.click();
		brc.sendKeys("MSC Statistic");
		brc.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[4]")).click();
		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[4]")).click();
		WebElement drc = driver.findElement(By.xpath("(//input[@class='select__input'])[4]"));
		drc.click();
		drc.sendKeys("A");
		drc.sendKeys(Keys.ENTER);
		Thread.sleep(5000);
		
		
		
		
		//
		driver.findElement(By.xpath("//div[@class=' css-1xc3v61-indicatorContainer']")).click();

		
		WebElement input = driver.findElement(By.xpath("//div[@class=' css-qbdosj-Input']//input"));
		input.sendKeys("Continuity and Derivability of a real valued function");

		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		WebElement frc = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@id,'react-select') and contains(@id,'-option-0')]")
//		WebElement frc = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//*[@id='react-select-12-option-0']/div")
		));
		frc.click();
		
		//div[contains(@class,'select__option') and contains(.,'Continuity and Derivability of a real valued function')]
		
		
		
		driver.findElement(By.xpath("(//div[contains(@class,'select__dropdown-indicator')])[5]")).click();

	
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement inputBox = wait1.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("(//div[contains(@class,'select__input-container')])[5]//input")
		));
		inputBox.sendKeys("Subject Handler");

		
		WebElement option = wait1.until(ExpectedConditions.visibilityOfElementLocated(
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
