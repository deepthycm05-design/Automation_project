package testpackageautomation;

import org.testng.annotations.Test;

import basepackageautomation.Baseclass;


public class Product_test extends Baseclass {
	
	@Test
	public void producttest()   {
		  
		 abc.loginclick();
	        abc.login("divyastuh@gmail.com", "DivyaS@123");
	        abc.loginbuttonclick();
      
	     sp.searchProduct();
	    
	    
	    pp.dropdownmethod();
	    pp.radiobutton();
	    pp.process();
	    pp.clickAddToCart();
	}

}
