package learningSelenium;

public class Customer {
	public static void main(String[] args) {
		
		Shop myshop = new Shop();
		myshop.apple();
		boolean banana = myshop.banana();
		System.out.println(banana);
		myshop.interestfreecash();
		System.out.println(Shop.cashlimit);
		
		Fruits myfruit = new Shop();
		myfruit.apple();
	}

}
 





