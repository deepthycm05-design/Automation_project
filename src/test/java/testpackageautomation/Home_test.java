package testpackageautomation;

import org.testng.annotations.Test;

import basepackageautomation.Baseclass;

public class Home_test extends Baseclass{
	  @Test
	    public void verifyHome() {
	        
		  
	        hp.LogoDisplayed();
	        hp.titleverification(); 
	        hp.getLinksCount();
            hp.clickLogin();
	        hp.clickRegister();
	    }
	 }
	       
	  
	    


