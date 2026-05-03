package pagepackageautomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration_page {
	 WebDriver driver;

	    public Registration_page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id="gender-female")WebElement gender;

	    @FindBy(id="FirstName")WebElement fname;

	    @FindBy(id="LastName") WebElement lname;

	    @FindBy(id="Email") WebElement email;

	    @FindBy(id="Password") WebElement password;

	    @FindBy(id="ConfirmPassword")WebElement confirmPassword;

	    @FindBy(id="register-button") WebElement registerBtn;

	    public void registerUser() {
	        gender.click();
	        fname.sendKeys("Divya");
	        lname.sendKeys("S");
	        email.sendKeys("divyastuh@gmail.com");
	        password.sendKeys("DivyaS@123");
	        confirmPassword.sendKeys("DivyaS@123");
	        registerBtn.click();
	    }
}
