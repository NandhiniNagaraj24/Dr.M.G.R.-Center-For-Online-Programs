package DrMGR;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Subclass  {
	
	
	@Test(priority=1)
	public void signup() throws InterruptedException {
		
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
	Thread.sleep(1000);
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
		fc.sendKeys("3:26 PM");
		WebElement ec = driver.findElement(By.xpath("//input[@name='toTime']"));
		ec.click();
		ec.sendKeys("11:50 PM");
		
	Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[6]")).click();
		driver.findElement(By.xpath("(//div[@class='select__indicator select__dropdown-indicator css-vchxqx-indicatorContainer'])[6]")).click();
		driver.findElement(By.xpath("(//div[@class='select__input-container css-qbdosj-Input'])[6]")).click();
		WebElement src = driver.findElement(By.xpath("(//input[@class='select__input'])[6]"));
		src.click();
		src.sendKeys("2023/Jul - 2025/Jul");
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
		driver.findElement(By.xpath("//div[@class=' css-1xc3v61-indicatorContainer']")).click();

		
		WebElement input = driver.findElement(By.xpath("//div[@class=' css-qbdosj-Input']//input"));
		input.sendKeys("Continuity and Derivability of a real valued function");

		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement frc = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//*[@id='react-select-12-option-0']/div")
		));
		frc.click();
		
		//div[contains(@class,'select__option') and contains(.,'Continuity and Derivability of a real valued function')]
		
		
		
		driver.findElement(By.xpath("(//div[contains(@class,'select__dropdown-indicator')])[9]")).click();

	
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement inputBox = wait1.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("(//div[contains(@class,'select__input-container')])[9]//input")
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
		driver.quit();

	}

	@Test(priority=2)
	
	public void create() throws InterruptedException, AWTException {
		
		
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
//			     driver.switchTo().alert().accept();
//			     System.out.println(driver.getTitle());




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

//				driver.findElement(By.xpath("//*[@id=\"zmmtg-root\"]/div/div[1]/div/button")).click();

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
				driver.quit();
				
}
	
	@Test(priority=3)
	public void student() throws InterruptedException, AWTException {
		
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
//		                WebDriverWait wait05 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		                WebElement pp14 = wait05.until(ExpectedConditions.elementToBeClickable(
//		                    By.xpath("")));
//		                pp14.click();
		                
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
		                Thread.sleep(20000);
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
		                
		                
		                Thread.sleep(20000);
		                WebDriverWait wait98 = new WebDriverWait(driver, Duration.ofSeconds(10));
		                WebElement pp19 = wait98.until(ExpectedConditions.elementToBeClickable(
		                    By.xpath("(//button[@class='mt-1 btn btn-primary'])[3]")));
		                pp19.click();
		               // pp19.sendKeys("Good");
		                
		                
		                WebDriverWait wait93 = new WebDriverWait(driver, Duration.ofSeconds(10));
		                WebElement pp9 = wait93.until(ExpectedConditions.elementToBeClickable(
		                    By.xpath("//input[@id='686f9e6a5479037ba6564438-yes']")));
		                pp9.click();
		                
		                
		                
		                Thread.sleep(20000);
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
		                
		                
		                
		                
		                
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
