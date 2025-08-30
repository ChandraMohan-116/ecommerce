package eComomercePackage;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import appUtils.WaitUtils;
import configTestData.ReadProperties;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageSteps {
	
//	static String uName = "qatrainer";
//	static String pWord = "admin1";
	static WebDriver driver;
	static ReadProperties prop = new ReadProperties();
	static  WaitUtils wUtils = new WaitUtils(driver,10);

	public static void main(String[] args)  {
		
		
		
		WebDriverManager.edgedriver().setup();
		 driver = new EdgeDriver();
		
		driver.navigate().to(prop.getAppUrl());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//Validating home page
		if(driver.getPageSource().contains("We Make Email Forms Easy")) {
			System.out.println("Home page launched successfully");
		}else {
			System.out.println("Failed to launch");
		}
		
		
		//sending inputs to user name text field
		WebElement uNameTextField = driver.findElement(By.name("user"));
		if(uNameTextField.isEnabled()) {
			uNameTextField.clear();
			System.out.println("user name text field clear");
			
			uNameTextField.sendKeys(prop.getUserName());
			
			System.out.println("Insert user name");
		}
		
		//sending inputs to password  text field
		WebElement passwordTextField = driver.findElement(By.name("pass"));
		if(passwordTextField.isEnabled()) {
			passwordTextField.clear();
			
			passwordTextField.sendKeys(prop.getPassword());
			System.out.println("Insert passwrod");
		}
		 
		
		//Clicking submit button
		WebElement submitButton = driver.findElement(By.name("btnSubmit"));
		if(submitButton.isEnabled()) {
			
			submitButton.click();
			
			System.out.println("Click submit button");
			
		}
		
		
//		try {
//			
//			WebElement errorMessage = driver.findElement(By.id("right_col_top_err"));
//			if(errorMessage.isDisplayed()) {
//				System.out.println(errorMessage.getText()+"\t"+"Login Fail");
//				driver.close();
//			}
//			
//		}catch(NoSuchElementException e) {
//			e.printStackTrace();
//		}
		
		
		
		//Clicking Logout
		
			try {
				
				
				WebElement logoutButton = driver.findElement(By.linkText("Logout"));
				if(logoutButton.isDisplayed()) {
					
					logoutButton.click();
					
					System.out.println("click logout"+"\t"+"User Login Success");
					driver.close();
				}
					
			}catch(NoSuchElementException a) {
				a.printStackTrace();
			}
			
		
			
			
		
		
		
		
		
		
	}

}
