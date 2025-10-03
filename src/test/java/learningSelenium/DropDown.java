package learningSelenium;

import java.util.List;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//select visible value
		WebElement fruits = driver.findElement(By.xpath("//select[@id='fruits']"));
		Select myfruits = new Select(fruits);
		myfruits.selectByVisibleText("Apple");
		myfruits.selectByVisibleText("Pine Apple");
		//select value
		
		WebElement country = driver.findElement(By.xpath("//select[@id='country']"));
		Select mycountry = new Select(country);
		mycountry.selectByValue("India");
		WebElement selectedcountry = mycountry.getFirstSelectedOption();
		System.out.println(selectedcountry.getText());
		
		WebElement heros = driver.findElement(By.xpath("superheros"));
		Select myhero = new Select(heros); 
		boolean iMul = myhero.isMultiple();
		System.out.println("isMultiple"+iMul);
		myhero.selectByValue("bp");
		myhero.selectByIndex(3);
		List<WebElement> get = myhero.getAllSelectedOptions();
		
		
		
		
	
		
		




	}









}
