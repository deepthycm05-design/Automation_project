package pagepackageautomation;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Product_page {
	   WebDriver driver;

	    public Product_page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Dropdown
	    @FindBy(xpath="//*[@id=\"products-orderby\"]")WebElement SortBy;
         @FindBy(xpath="/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[3]/div[1]/div[1]/div/div[2]/h2/a")WebElement product;
	    //radio button
	    @FindBy(xpath="//*[@id=\"product_attribute_72_5_18_53\"]")WebElement processor;
       //Add to Cart
	    @FindBy(xpath="//*[@id=\"add-to-cart-button-72\"]")WebElement addToCartBtn;

	    public void dropdownmethod() {
	    	Select sel=new Select(SortBy);
	    	sel.selectByVisibleText("Position");}
	    	
	    public void radiobutton() {
	    	if(!product.isSelected()) {
	    		
	    	product.click();}
	    }
	    public void process() {
	    	processor.click();
	    }
	    
	     public void clickAddToCart() {
	        addToCartBtn.click();
}}
