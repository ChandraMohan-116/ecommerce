package testNGExamples;

import org.apache.log4j.PropertyConfigurator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import appPageObjects.LoginPageObjects;
import browserConfig.DriverFactory;
import configTestData.ReadProperties;


public class LoginPageExample {
    WebDriver driver;
    LoginPageObjects loginPage;
    ReadProperties prop = new ReadProperties();
    
     static final Logger logger = LogManager.getLogger(LoginPageExample.class);
    
    @BeforeTest
    public void setup() throws InterruptedException {
    		DriverFactory.launchBrowser(prop.getBrowserType(), prop.getAppUrl());
    		Thread.sleep(3000);
    		loginPage = new LoginPageObjects(DriverFactory.getDriver());
    }

    @Test
    public void testValidLogin() throws InterruptedException {
    	 PropertyConfigurator.configure("src/main/resources/log4j.properties");
    	    
    	loginPage.insertUserName("qatrainer");
    	logger.info("enter user name");
        loginPage.insertPassword("admin123");
        logger.info("enter password");
        loginPage.clickSubmit();
        logger.info("click submit button");
        Thread.sleep(3000);
        loginPage.clickLogout();     
    }

   

    @AfterMethod
    public void tearDown() {
    	DriverFactory.quitBrowser();
    }
}
