package pagepackageautomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	   WebDriver driver;

	    public Login_Page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(linkText="Log in")WebElement loginLink;

	    @FindBy(id="Email") WebElement email;

	    @FindBy(id="Password")WebElement password;

	    @FindBy(xpath="//input[@value='Log in']")WebElement loginBtn;

	    public void loginclick() {
	    	 loginLink.click();
	    }
	    
	    
	    public void login(String user, String pass) {
	       
	        email.sendKeys(user);
	        password.sendKeys(pass);
	       
	}
	    
	    public void loginbuttonclick() {
	    	 loginBtn.click();
	    }
}
