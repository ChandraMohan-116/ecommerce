package appPageObjects;

import org.apache.log4j.PropertyConfigurator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import appUtils.proUtils;
import browserConfig.DriverFactory;


public class LoginPageObjects {
    WebDriver driver;
    proUtils proutils = new proUtils(DriverFactory.getDriver());
//    private static final Logger logger = LogManager.getLogger(LoginPageObjects.class);
   
    @FindBy(name = "user")
    WebElement usernameInput;

    @FindBy(name = "pass")
    WebElement passwordInput;

    @FindBy(name = "btnSubmit")
    WebElement loginButton;
    
    By usernameInput1 = By.name("user");
    By passwordInput1 = By.name("passwordInput");
    By loginButton1 = By.name("btnSubmit");
    
    @FindBy(xpath = "//a[contains(text(),'Logout')]")
    WebElement logout;
    
    @FindBy(id = "right_col_top_err")
    WebElement errorMessage;
    

//    String submitButton = "//input[@name='reqkey']";
//    String textBoxElement = "//label[contains(text(),'wipro')]/following::input[@tabindex='1']";
   
    public LoginPageObjects(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        
    }

    public void insertUserName(String un) {
    	proutils.highlightElement(usernameInput);
    	proutils.enterText(usernameInput, un);
//    	logger.info("Step Pass", un);
    	
//    	usernameInput.sendKeys(un);
//        String usernameLabel = "User Name";
//        driver.findElement(By.xpath(textBoxElement.replace("wipro", usernameLabel))).sendKeys(un);;
    }

    
    public void insertPassword(String pw) {
    	proutils.highlightElement(passwordInput);
    	proutils.enterText(passwordInput, pw);
    	
//    	passwordInput.sendKeys(password);
    }
    
    public void clickSubmit() {
    	proutils.highlightElement(loginButton);
//    	proutils.highlightAndClick(loginButton);
    	
    	loginButton.click();
    	
    	
    	
//    	value = "Login";
//    	driver.findElement(By.xpath(submitButton.replace("reqkey", value)));
//    	
    	try {
    		
    		System.out.println(errorMessage.getText()+"\t"+"Login Fail");
    		Assert.assertTrue(false, "Login Fail");
    
    	}catch(NoSuchElementException e) {
    		e.printStackTrace();
    	}
    	
    	
    	
    }
    
    
    public void clickLogout() {
    	
    		
    		
    			logout.click();
    			System.out.println("Login Success");
    			
    }
    
    
   
}
