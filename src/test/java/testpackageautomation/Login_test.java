package testpackageautomation;

import org.testng.annotations.Test;

import basepackageautomation.Baseclass;
import utilities.Excel_utils;

public class Login_test extends Baseclass {
	
	@Test
	public void datadriven() {
		  
		abc.loginclick();
		
	    String xy = "C:\\Users\\DEEPTHY VINAY\\Desktop\\automation.xlsx";
        String Sheet = "Sheet1";

        int rowCount = Excel_utils.getRowCount(xy, Sheet);

        for (int i = 1; i <= rowCount; i++) {

            String Email = Excel_utils.getCellValString(xy, Sheet, i, 0);
            System.out.println("email " + Email);

            String Pwd = Excel_utils.getCellValString(xy, Sheet, i, 1);
            System.out.println("password " + Pwd);

            driver.get("https://demowebshop.tricentis.com/login");

            abc.login(Email, Pwd);
            abc.loginbuttonclick();

            // Validation
            String expectedurl = "https://demowebshop.tricentis.com/login";
            String actualurl = driver.getCurrentUrl();

            if (expectedurl.equals(actualurl)) {
                System.out.println("Login Failed");
            } else {
                System.out.println("Login Passed");
            }
        }
    }}


