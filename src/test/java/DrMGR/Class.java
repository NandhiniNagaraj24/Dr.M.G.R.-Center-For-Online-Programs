package DrMGR;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Class {
	
	public static void main	(String[] args) throws InterruptedException, AWTException {
		//Open the chrome browser;
		// Set Chrome preferences for camera, mic, notifications
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.media_stream_camera", 1); // 1=Allow
        prefs.put("profile.default_content_setting_values.media_stream_mic", 1);
        prefs.put("profile.default_content_setting_values.notifications", 1);
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        // Launch browser with pre-set permissions
        WebDriver driver = new ChromeDriver(options);
       // driver.manage().window().maximize();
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
			
				
				Thread.sleep(5000);
				// STEP 1: Wait for Share button
				WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(20));
				WebElement shareBtn = wait11.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("/html/body/div[19]/div/div/div/div[2]/div/div/button")
				));
                shareBtn.click();
				//Thread.sleep(5000);
				// STEP 1: Wait for Share button
                
                
                driver.switchTo().defaultContent();  // reset

                int frameCount = driver.findElements(By.tagName("iframe")).size();
                System.out.println("Found iframes: " + frameCount);

                for (int i = 0; i < frameCount; i++) {
                    driver.switchTo().frame(i);
                    try {
                        WebElement leaveBtn = driver.findElement(By.xpath("//*[text()='Leave']"));
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", leaveBtn);
                        System.out.println("✅ Leave button clicked inside iframe " + i);
                        driver.switchTo().defaultContent();
                        break;
                    } catch (Exception e) {
                        driver.switchTo().defaultContent();
                    }
                }
               
                WebDriverWait wait111 = new WebDriverWait(driver, Duration.ofSeconds(20));

                try {
                    // 🔹 Switch to iframe first (adjust index or locator if needed)
                    driver.switchTo().frame(0);  
                    // If multiple iframes, use:
                    // driver.switchTo().frame(driver.findElement(By.cssSelector("iframe")));

                    // 🔹 Wait until "Leave Meeting" button is clickable
                    WebElement leaveBtn = wait111.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(.,'Leave Meeting')]")
                        )
                    );

                    // 🔹 Click the button
                    leaveBtn.click();
                    System.out.println("✅ Leave Meeting button clicked successfully!");

                    // Switch back to default content
                    driver.switchTo().defaultContent();

                } catch (Exception e) {
                    System.out.println("❌ Could not click Leave Meeting button: " + e.getMessage());
                }

                
                
                WebDriverWait wait10 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement yesOption = wait10.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba656442c-yes']")));
                yesOption.click();
                
                //click the button
                
                WebDriverWait wait102 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement yesOption1 = wait102.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba656442d-yes']")));
                yesOption1.click();
                
                //clcick button
                WebDriverWait wait09 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement Option1 = wait09.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba656442e-yes']")));
                Option1.click();
                
                //click the images
                
                WebDriverWait wait00 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement Op = wait00.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[@class='rating-box '])[4]")));
                Op.click();
                
                
                //click the 
                
                WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp = wait0.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[@class='rating-box '])[9]")));
                pp.click();
                
                
                // click the button 
                WebDriverWait wait02 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp1 = wait02.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba6564431-yes']")));
                pp1.click();
                
                
                //select the options
                WebDriverWait wait03 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp12 = wait03.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@id='686f9e6a5479037ba6564432']")));
                pp12.click();
                pp12.sendKeys("yes");
                pp12.sendKeys(Keys.ENTER);
                
                
                // options
                WebDriverWait wait04 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp13 = wait04.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//option[@value='Yes']")));
                pp13.click();
                
                //click the fille
//                WebDriverWait wait05 = new WebDriverWait(driver, Duration.ofSeconds(10));
//                WebElement pp14 = wait05.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("")));
//                pp14.click();
                
                // upload fille
                Thread.sleep(20000);
                WebDriverWait wait06 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp15 = wait06.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//button[@class='mt-1 btn btn-primary'])[1]")));
                pp15.click();
                
                
                // send the value
                WebDriverWait wait07 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp16 = wait07.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba6564434']")));
                pp16.click();
                pp16.sendKeys("Good");
                
                // upload file
                Thread.sleep(1000);
                WebDriverWait wait08 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp17 = wait08.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//button[@class='mt-1 btn btn-primary'])[2]")));
                pp17.click();
               
                //
                WebDriverWait wait90 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp18 = wait90.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba6564436']")));
                pp18.click();
                pp18.sendKeys("Good");
                
                
                Thread.sleep(1000);
                WebDriverWait wait98 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp19 = wait98.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//button[@class='mt-1 btn btn-primary'])[3]")));
                pp19.click();
               // pp19.sendKeys("Good");
                
                
                WebDriverWait wait93 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp9 = wait93.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba6564438-yes']")));
                pp9.click();
                
                
                
                Thread.sleep(1000);
                WebDriverWait wait92 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp23 = wait92.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[2]/div/div[1]/div/div/div[2]/div[3]/div/div[14]/div/div/div/div[4]")));
                pp23.click();
                
				
                
                WebDriverWait wait94 = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement pp21 = wait94.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='686f9e6a5479037ba656443a']")));
                pp21.click();
                pp21.sendKeys("Good");


                
                WebDriverWait wait1111 = new WebDriverWait(driver, Duration.ofSeconds(20));

                // Wait until modal appears
                WebElement modal = wait1111.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div[role='dialog']"))); // modal container

                // Wait until Submit button inside modal is clickable
                WebElement submitBtn = wait1111.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='dialog']//button[text()='Submit']")));

                // Click Submit
                submitBtn.click();

                System.out.println("✅ Submit button clicked successfully.");
                
                
                
                
                
                
                
                
                
//					driver.findElement(By.xpath("//input[@id='686f9e6a5479037ba656442c-yes']")).click();
				
				
	}
}
