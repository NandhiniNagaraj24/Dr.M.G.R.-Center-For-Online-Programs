package DrMGR;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Student {
	public static void main(String[] args) throws InterruptedException, AWTException {
		//Open the chrome browser;
		WebDriver driver = new ChromeDriver();
		driver.get("https://testlearn.onlineprograms.in/login");
	
		Thread.sleep(2000);
		//Login the Email id and password ;
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys("studentmsc2@lms.com");
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div/div/div[2]/div/form/div[2]/div[2]/input")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@id='remember-me']")).click();
		//Verify the signup button;
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//div[@class='bookmark-wrapper d-flex align-items-center']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//span[@class='menu-item text-truncate fw-bold'])[2]")).click();
	   // Thread.sleep(2000);
	    
         //Click on the live class button
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement goLive = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//*[@id=\"root\"]/div[1]/div[2]/div[3]/div/div/div[4]/div/div[2]/div/div[1]/div/div/div[1]/div/div/div/div/div[3]/div[2]/button")
	    ));

	    try {
	        // Normal click
	        goLive.click();
	    } catch (Exception e) {
	        // If not working → use JavaScript click
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", goLive);
	    }
	    
	   //Click on the agree button and iframe 
	    
	    
	     WebDriverWait wait33 = new WebDriverWait(driver, Duration.ofSeconds(15));

	
		WebElement iframeElement = wait33.until(
		        ExpectedConditions.presenceOfElementLocated(By.className("liveclass-popup"))
		);


		driver.switchTo().frame(iframeElement);

		
		WebElement agreeButton = wait33.until(
		        ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Agree']"))
		);
		agreeButton.click();

		
		driver.switchTo().defaultContent();

	
//	
//		
//		 // Set Chrome preferences
//        Map<String, Object> prefs = new HashMap<>();
//        prefs.put("profile.default_content_setting_values.media_stream_camera", 1); // Allow camera
//        prefs.put("profile.default_content_setting_values.media_stream_mic", 1);    // Allow mic
//        prefs.put("profile.default_content_setting_values.notifications", 1);       // Allow notifications
//
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("prefs", prefs);
//
//        // Launch Chrome with options
//        WebDriver driver1 = new ChromeDriver(options);
//        driver1.get("https://testlearn.onlineprograms.in"); // Replace with your site
//
//        // Wait popup appears
//        Thread.sleep(4000);
//
//        // Handle with Robot
//        Robot robot = new Robot();
//
//        // Press TAB (move focus to "Allow while visiting the site")
//        robot.keyPress(KeyEvent.VK_TAB);
//        robot.keyRelease(KeyEvent.VK_TAB);
//        Thread.sleep(500);
//
//        // Press ENTER (select Allow)
//        robot.keyPress(KeyEvent.VK_ENTER);
//        robot.keyRelease(KeyEvent.VK_ENTER);
//    
		
		
		
		Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.media_stream_mic", 1);     // 1 = Allow
        prefs.put("profile.default_content_setting_values.media_stream_camera", 1); // 1 = Allow

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        // Start Chrome with options
        WebDriver driver1 = new ChromeDriver(options);

        // Open Zoom Join URL (replace with actual meeting ID)
        driver.get("https://zoom.us/wc/join/your_meeting_id");

        System.out.println("Zoom meeting page opened with mic & camera permissions allowed.");
 
		
		
		
		
		
		
		
		
		
	
//	
//	ChromeOptions options = new ChromeOptions();
//	
//	HashMap<String, Integer> conentSettings = new HashMap<String, Integer>();
//	HashMap<String, Object> profile = new HashMap<String, Object>();
//	HashMap<String, Object> prefs = new HashMap<String, Object>();
//	
//	
//	conentSettings.put("media_stream_mic", 1);
//	profile.put("managed_default_content_settings", conentSettings);
//	prefs.put("profile", profile);
//	options.setExperimentalOption("prefs", prefs);
//	
//	WebDriver driver1 = new ChromeDriver(options);
//	driver1.get("https://testlearn.onlineprograms.in/student/event/join-meeting/?e=68b520d35bd490a044f9d18a&f=682c35dd8d8fb1434bb95dc9");
//	
//	
//	
	
	
	
}
	

}
