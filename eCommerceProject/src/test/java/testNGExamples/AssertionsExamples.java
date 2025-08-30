package testNGExamples;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertionsExamples {
	
//	String actname = "selenium";
//	String expname = "Selenium";
//	SoftAssert softAssert = new SoftAssert();
	WebDriver driver ;
	static Logger logger = Logger.getLogger(AssertionsExamples.class);
//	
	@Test
	public void verifyText() throws InterruptedException   {
	    PropertyConfigurator.configure("src\\main\\java\\configTestData\\log4j.properties");
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("user")).sendKeys("qatrainer");
		logger.info("enter username");
		driver.findElement(By.name("pass")).sendKeys("admin123");
		logger.info("enter password");
		WebElement button = driver.findElement(By.name("btnSubmit"));
		if(button.isEnabled()) {
		logger.info("click submit button");
		}else
		{
			logger.error("Fails to click");
		}
		
		
		
		Thread.sleep(3000);
		driver.close();
		
	}
	
	

}
