package Practise;

import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;

public class EnableandDescription {
	
	@Test(description = "this is not able")
	public void main() {
		System.out.println("signUp");
	}
	@Test
	public void main1() {
		System.out.println("login");
		throw new NoSuchElementException("no such a element");
		
	}
	@Test//(dependsOnMethods = "Practise.EnableandDescription.login",alwaysRun = true)
	public void main2() {
		System.out.println("search");
	}
		
		
		
		
		
		
		
		
		
	

}
