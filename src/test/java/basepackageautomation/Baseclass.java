package basepackageautomation;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepackageautomation.Cart_page;
import pagepackageautomation.Home_Page;
import pagepackageautomation.Login_Page;
import pagepackageautomation.Product_page;
import pagepackageautomation.Registration_page;
import pagepackageautomation.Search_page;


public class Baseclass {
	 
	public static WebDriver driver;
	public Home_Page hp;
	public Registration_page rp;
	public Login_Page abc;
	public Search_page sp;
	public Product_page pp;
	public Cart_page cp;
	
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;

	    @BeforeSuite
	    public void reportsetup() {
	    	
	    	reporter=new ExtentSparkReporter("./Reports/mainprojectreport.html");
	    	reporter.config().setDocumentTitle("Project_report");
	    	reporter.config().setReportName("Functional Test");
	    	reporter.config().setTheme(Theme.DARK);
	    	
	    	extent=new  ExtentReports();
	    	extent.attachReporter(reporter);
	    	
	   
	    	extent.setSystemInfo("Tester_name", "Deepthy C M");
	    	extent.setSystemInfo("Browsername", "Chrome");}
	    
	    @BeforeClass
	    public void setup() {
	    	
	        driver = new ChromeDriver();
	       driver.get("https://demowebshop.tricentis.com/");
	       driver.manage().window().maximize();
	      
	    }
	    @BeforeMethod
	    public void mthd(Method method) {
	    	
	    	test = extent.createTest(method.getName());
	    	 hp=new Home_Page(driver);
	    	 
            rp=new Registration_page(driver);
            
            abc=new Login_Page(driver);
          
	        sp=new Search_page(driver);
	        
	       pp=new Product_page(driver);
	       
	       cp=new Cart_page(driver);
	       
	    }
	 
        @AfterMethod
	    public void aftmthd(ITestResult result)throws Exception {
	    	if(result.getStatus()==ITestResult.FAILURE) {
	    		test.log(Status.FAIL,"test case failed is " +result.getName());
	    		test.log(Status.FAIL,"test case failed is " +result.getThrowable());
	    	}
	    	else if(result.getStatus()==ITestResult.SUCCESS) {
	    		test.pass("Test passed : " +result.getName());
	    	}
	    	else if(result.getStatus()==ITestResult.SKIP) {
	    		test.pass("Test Skipped : " +result.getName());
	    	}
	    }

       @AfterClass
	    public void tearDown() {

    	   if (driver != null) {
   			driver.quit();
   		}
   	
	    }
       @AfterSuite
   	public void reportTeardown() {
   		extent.flush();   
   	}
   }
	
	    	
	    

	   


