package testpackageautomation;

import org.testng.annotations.Test;

import basepackageautomation.Baseclass;


public class Cart_Test extends Baseclass {
	@Test(priority=1)
	public void cartTest() throws Exception  {
		  
		 abc.loginclick();
	        abc.login("divyastuh@gmail.com", "DivyaS@123");
	        abc.loginbuttonclick();
	       
	     
	      sp.searchProduct();
	      
	    pp.dropdownmethod();
	    pp.radiobutton();
	    pp.process();
	    pp.clickAddToCart();
	
        
	    cp.clickcart();
	    cp.screenshot();
	    
}}
