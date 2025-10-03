package learningSelenium;

import java.util.Iterator;
import java.util.List;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.collect.Table;

import net.bytebuddy.asm.MemberSubstitution.Substitution.ForFieldAccess.FieldResolver.ForElementMatcher;

public class WebTable {

@Test
	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/table");
		WebElement table = driver.findElement(By.id("simpletable"));
		List<WebElement> tab = table.findElements(By.tagName("th"));
		for (WebElement TAB : tab) {
			String text = TAB.getText();
			System.out.println(text);

		}
		List<WebElement>Cal = table.findElements(By.tagName("tbody"));
		for (WebElement CALU : Cal) {
			String sr = CALU.getText();
			System.out.println(sr);

		}

         
		for(int i = 0; i<args.length;i++) {
			//System.out.println("Argument " + i + ": " + args[i]);
			List<WebElement> rows = tab.get(i).findElements(By.tagName("td"));
			WebElement lastname = rows.get(i);
			String text = lastname.getText();	
			System.out.println(text);
			
			if (text.equals("man")) {
				WebElement input = rows.get(3).findElement(By.tagName("input"));
				input.click();
			}
		}
	
		
	}        
}      

	


         
         