package pagepackageautomation;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import utilities.WaitHelper;

public class Home_Page {
	  WebDriver driver;

	    public Home_Page(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver,this);
	    }

	    @FindBy(xpath="//img[@alt='Tricentis Demo Web Shop']")WebElement logo;

	    @FindBy(tagName="a")List<WebElement> links;

	    @FindBy(linkText="Register")WebElement registerBtn;

	    @FindBy(linkText="Log in")WebElement loginBtn;

	    public void LogoDisplayed(){
	    Boolean result = logo.isDisplayed();
		System.out.println("The result is " + result);

	    }

	    public void titleverification(){
	        String expected_title="Demo Web Shop Sample Application by Tricentis";
	        String actual_title=driver.getTitle();
	        if(expected_title.equals(actual_title)) {
	      System.out.println("title matched") ; 	
	        }
	        else {
	        	System.out.println("Title is not matching");
	        }
	    	
	    }

	    public void getLinksCount(){
	     int count=links.size();
	     System.out.println("The number of links available = "+count);
	    }

	    public void clickRegister(){
	        WaitHelper.waitTime();
	        registerBtn.click();
	    }

	    public void clickLogin(){
	        WaitHelper.waitTime();
	        loginBtn.click();
	    }
	}

	  