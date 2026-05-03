package testpackageautomation;

import org.testng.annotations.Test;

import basepackageautomation.Baseclass;
import pagepackageautomation.Login_Page;
import pagepackageautomation.Search_page;

public class Search_test extends Baseclass {
	@Test
	public void searchTest()   {
		  
		 Login_Page abc = new Login_Page(driver);
		 abc.loginclick();
	        abc.login("divyastuh@gmail.com", "DivyaS@123");
	        abc.loginbuttonclick();
      
	    Search_page sp = new Search_page(driver);
	    sp.searchProduct();
}}
