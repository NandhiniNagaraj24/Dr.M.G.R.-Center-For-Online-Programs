package Practise;

import org.testng.annotations.Test;

public class Groups {
	
	@Test(groups = "smoke")
	
	public void signup() {
		System.out.println("signup");
	}
    @Test(groups = "sanity")
	public void login() {
		System.out.println("login");
	}
	@Test(groups = "reg")
	public void search() {
		System.out.println("search");
		
	}
	@Test(groups = "smoke")
	public void product() {
		System.out.println("product");
	}
}



