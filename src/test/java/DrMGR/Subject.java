package DrMGR;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Subject  {



	public static void main(String[] args) throws InterruptedException, AWTException, MalformedURLException {
		
		//Open the chrome browser;
		
		// Set Chrome preferences for camera, mic, notifications
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.media_stream_camera", 1); // 1=Allow
		
		prefs.put("profile.default_content_setting_values.media_stream_mic", 1);
		prefs.put("profile.default_content_setting_values.notifications", 1);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		

		// Auto-select "Entire Screen"
		options.addArguments("--auto-select-desktop-capture-source=Entire screen");

		// Skip UI popup for media (camera/mic/screen)
		options.addArguments("--use-fake-ui-for-media-stream");


		// Launch browser with pre-set permissions
		WebDriver driver = new ChromeDriver(options);
		// driver.manage().window().maximize();
		driver.get("https://testlearn.onlineprograms.in/login");

	    // System.out.println(driver.switchTo().alert().getText());
//	     driver.switchTo().alert().accept();
//	     System.out.println(driver.getTitle());




		//		WebDriver driver = new ChromeDriver();
		//		driver.get("https://testlearn.onlineprograms.in/login");
		//driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		Thread.sleep(2000);
		//driver.switchTo().frame(0);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("subjecthandler@lms.com");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[2]/div[2]/input")).sendKeys("1234");
		//Thread.sleep(5000);	
		driver.findElement(By.xpath("//input[@id='remember-me']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		// Click on the menu button
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//li[contains(@class,'mobile-menu')]")
				));
		
		menu.click();
		//driver.findElement(By.xpath("(//span[@class='menu-item text-truncate fw-bold'])[2]")).click();            
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement ssc = wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='menu-item text-truncate fw-bold'])[2]")));
		ssc.click();

		//click the live class
		WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement trc = wait0.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(@class,'jointNowLiveBtn')]")

				));

		trc.click();


		Thread.sleep(2000);
		String ss=driver.getCurrentUrl();
		System.out.println(ss);

		// create the iframe
		WebDriverWait wait33 = new WebDriverWait(driver, Duration.ofSeconds(15));


		WebElement iframeElement = wait33.until(
				ExpectedConditions.presenceOfElementLocated(By.className("liveclass-popup"))
				);


		driver.switchTo().frame(iframeElement);


		WebElement agreeButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Agree']"))
				);
		agreeButton.click();


		driver.switchTo().defaultContent();






		//permission prompt popup

		//		



		ChromeOptions options1 = new ChromeOptions();
		//options1.setExperimentalOption("prefs", prefs1);


		// Wait popup appears
		Thread.sleep(4000);

		// Handle with Robot
		Robot robot = new Robot();

		// Press TAB (move focus to "Allow while visiting the site")
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(500);

		// Press ENTER (select Allow)
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

//		driver.findElement(By.xpath("//*[@id=\"zmmtg-root\"]/div/div[1]/div/button")).click();

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));

		// STEP 1: Switch to iframe if present
		driver.switchTo().frame(0);   // If not working, try frame(1) or find frame by name/id

		// STEP 2: Wait for button with text 'Join'
		WebElement joinBtn = wait1.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//button[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'JOIN')]")
		));

		// STEP 3: Try normal click
		try {
		    joinBtn.click();
		    System.out.println("✅ Join button clicked");
		} catch (Exception e) {
		    // Fallback: JavaScript click
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].click();", joinBtn);
		    System.out.println("⚡ Join button clicked with JS");
		  }
	
		
		Thread.sleep(20000);
		// STEP 1: Wait for Share button
		WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement shareBtn = wait11.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//footer//button[contains(.,'Share')]")
		));

		// STEP 2: Try normal click
		try {
		    shareBtn.click();
		    System.out.println("✅ Share button clicked");
		} catch (Exception e) {
		    // STEP 3: Fallback - JavaScript click
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].click();", shareBtn);
		    System.out.println("⚡ Share button clicked with JS");
		}
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
		    "var btn = arguments[0];" +
		    "btn.dispatchEvent(new MouseEvent('mouseover', {bubbles: true}));" +
		    "btn.dispatchEvent(new MouseEvent('mousedown', {bubbles: true}));" +
		    "btn.dispatchEvent(new MouseEvent('mouseup', {bubbles: true}));" +
		    "btn.dispatchEvent(new MouseEvent('click', {bubbles: true}));",
		    shareBtn
		);
		System.out.println("⚡ Share button clicked with full JS events");
		
		
		
		
		
	Thread.sleep(2000);	
		
		// Open new tab
		driver.switchTo().newWindow(WindowType.TAB);

		// Go to another URL
		driver.get("https://www.youtube.com/");

		// Print title
		System.out.println("New Tab Title: " + driver.getTitle());
		

		//  Find the search box and type
		WebElement searchBox = driver.findElement(By.name("search_query"));  // Google's search box
		searchBox.sendKeys("Dr.M.G.R online program");
		searchBox.sendKeys(Keys.ENTER);

		//  Press Enter
		searchBox.sendKeys(Keys.RETURN);
		//  Wait for results to load and click first video
		WebDriverWait wait111 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement firstVideo = wait111.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("(//a[@id='video-title'])[1]")   // first search result video
		));
		firstVideo.click();
		
		
		
		
		

			

	} 
	  
}

	




































