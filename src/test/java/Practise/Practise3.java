package Practise;

import org.testng.annotations.Test;

public class Practise3 {
	//priority and depends
	
	@Test
	public void login() {
		System.out.println("login");
		
	}

	@Test(dependsOnMethods = "login",priority = 1)
	public void searchProduct() {
		System.out.println("searchProduct");
	}
	
	
	@Test(dependsOnMethods = "searchProduct" ,priority = 2)
	public void signUp() {
		System.out.println("signUp");
	}
	
	@Test(dependsOnMethods = "signUp",priority = 3)
	
	public void point() {
		System.out.println("point");
		//throw new RuntimeException();
	}
	
}

//driver.findElement(By.xpath("(//span[@class='menu-item text-truncate fw-bold'])[2]")).click();            
//WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement mmn = wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='menu-item text-truncate fw-bold'])[5]")));
//mmn.click();
//WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
//WebElement aa = wait6.until(ExpectedConditions.elementToBeClickable(
//    By.xpath("//button[contains(@class,'jointNowLiveBtn')]")
//));
//aa.click();
//WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(15));
//WebElement btn = wait7.until(ExpectedConditions.elementToBeClickable(
//        By.xpath("(//button[@type='button'])[5]")));
//btn.click();
//driver.findElement(By.xpath("(//button[@class='btn btn-primary'])[2]")).click();
////driver.findElement(By.xpath("(//button[@type='button'])[5]")).click();
////
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb733b']")).sendKeys("Nothing to say");
//driver.findElement(By.xpath("//select[@id='687e34f1ca1a266c80fb733c']")).click();
//driver.findElement(By.xpath("//option[@value='co1']")).click();
//driver.findElement(By.xpath("//select[@id='687e34f1ca1a266c80fb733d']")).click();
//driver.findElement(By.xpath("//option[@value='L1']")).click();
//driver.findElement(By.xpath("//select[@id='687e34f1ca1a266c80fb733e']")).click();
//driver.findElement(By.xpath("//option[@value='Engineering Chemistry']")).click();
//driver.findElement(By.xpath("//select[@id='687e34f1ca1a266c80fb733f']")).click();
//driver.findElement(By.xpath("//option[@value='OR1']")).click();
//driver.findElement(By.xpath("//select[@id='687e34f1ca1a266c80fb7341']")).click();
//driver.findElement(By.xpath("//option[@value='Youtube']")).click();
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb7342']")).sendKeys("This tool is very nice");
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb7343']")).sendKeys("12345");
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb7344']")).sendKeys("1");
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb7345']")).sendKeys("200");
//driver.findElement(By.xpath("//input[@id='687e34f1ca1a266c80fb7346']")).sendKeys("Subject");
//driver.findElement(By.xpath("//button[@class='mt-1 btn btn-primary']")).click();
//driver.findElement(By.xpath("(//div[@class='rating-box '])[4]")).click();
//driver.findElement(By.xpath("//div[@class='alert alert-danger w-100 p-1']")).click();
//driver.findElement(By.xpath("(//button[@class='btn btn-primary'])[2]")).click();
//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//driver.findElement(By.xpath("//*[@id=\"zmmtg-root\"]/div/div/div[2]/div[2]/button[2]")).click();
// String ss= driver.getCurrentUrl();
//System.out.println(ss);
    

// Thread.sleep(2000);



//driver.findElement(By.xpath("(//button[@type='button'])[1]")).click();
//driver.findElement(By.xpath("(//span[@class='align-middle'])[2]")).click();
//Thread.sleep(2000);
//	WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
//	WebElement ssl = wait4.until(ExpectedConditions.elementToBeClickable(
//	    By.xpath("//li[contains(@class,'mobile-menu')]")
//	));
//	ssl.click();










