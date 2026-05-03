package pagepackageautomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search_page {
	  WebDriver driver;

	    public Search_page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id="small-searchterms")WebElement searchBox;

	    @FindBy(xpath="//input[@value='Search']")WebElement searchBtn;

	    public void searchProduct()  {
	    	searchBox.sendKeys("Computer");
	        searchBtn.click();
	    }
}
