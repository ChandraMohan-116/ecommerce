package testNGExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import appUtils.screenshot;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportExample {
	
	WebDriver driver;
	
	
	@Test
	public void reportExtent() throws InterruptedException {
		
	    ExtentSparkReporter reporter = new ExtentSparkReporter("eCommerceProject\\Reports.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        // Step 2: Create Test
        ExtentTest test = extent.createTest("Login Test")
                                .assignAuthor("Nagaraju")
                                .assignCategory("Regression")
                                .assignDevice("Chrome");
		
		
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get("https://www.mycontactform.com");
	test.log(Status.INFO, "Launching browser");
	screenshot.captureScreenshot(driver, "contact form home page");
	 String navScreenshot = screenshot.captureScreenshot(driver, "contact form home page");
     test.pass("Navigated to Google",
             MediaEntityBuilder.createScreenCaptureFromPath(navScreenshot).build());
	
	
	driver.manage().window().maximize();
	
	driver.findElement(By.name("user")).sendKeys("qatrainer");
	test.log(Status.INFO, "Entering user name");
	screenshot.captureScreenshot(driver, "user name");
	String username = screenshot.captureScreenshot(driver, "user name");
    test.pass("Navigated to Google",
            MediaEntityBuilder.createScreenCaptureFromPath(username).build());
	
	
	
	driver.findElement(By.name("pass")).sendKeys("admin123");
	test.log(Status.INFO, "Entering password");
	
	
	WebElement button = driver.findElement(By.name("btnSubmit"));
	
	if(button.isEnabled()) {
		button.click();
		test.log(Status.PASS, "clicked submit button successfully");
		
	}else
	{
		test.log(Status.FAIL, "Fails to click submit button");
	}
	
		
	Thread.sleep(3000);
	
	WebElement signout = driver.findElement(By.xpath("//a[contains(text(),'Logout')]"));
	if(signout.isEnabled()) {
		signout.click();
		test.log(Status.PASS, "clicked signout"+"Login success");
		
	}else
	{
		test.log(Status.FAIL, "Fails to click logout button");
	}
	
	driver.close();
	test.log(Status.INFO, "browser closed successfully");
	
	
	 extent.flush();

	}
}
