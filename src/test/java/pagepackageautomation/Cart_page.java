package pagepackageautomation;
import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_page {
	WebDriver driver;

    public Cart_page(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    
    @FindBy(xpath="//*[@id=\"topcartlink\"]/a/span[1]")WebElement shopping_cart;
    
    public void clickcart() {
    	shopping_cart.click();
    }
    //Screenshot
    public void screenshot() throws Exception {
    	File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\DEEPTHY VINAY\\Desktop\\Selenium\\Screenshot\\automation.png"));
		System.out.println("Screenshot saved successfully");
		Thread.sleep(5000);
		}

    }
    
    
