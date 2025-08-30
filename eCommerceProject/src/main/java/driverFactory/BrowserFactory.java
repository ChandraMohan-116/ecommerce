package driverFactory;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import appUtils.WaitUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
    
	
	public static String expUrl = "https://www.mycontactform.com/";
	static String actTitle = "Free Contact and Email Forms - myContactForm.com";
	static WebDriver driver;
	static ChromeDriver cDriver;
	static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	static WaitUtils wUtils = new WaitUtils(driver,10);
	
	public static WebDriver startBrowser(String browserType) {
		
		if(browserType.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();  
		    options.addArguments("--incognito");
		    options.addArguments("--start-maximized");
		     cDriver = new ChromeDriver(options);
		}else if(browserType.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}else if(browserType.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		
		
		driver.get(expUrl);
		driver.manage().window().maximize();
		driver.navigate().refresh();
		String pageTitle = driver.getTitle();
		System.out.println(pageTitle);
		
		//validating page title
		if(actTitle.equals(pageTitle)) {
			System.out.println("Page title is matching" + pageTitle);
		}else
		{
			System.out.println("Failed to match title" + actTitle);
		}
		
//		print Run time url
		String actUrl = driver.getCurrentUrl();
		System.out.println(actUrl);
		
		//validating page url
		if(expUrl.equals(actUrl)) {
			System.out.println("URL is verified");
		}else
		{
			System.out.println("Does not verified");
		}
		
		if(driver.getPageSource().contains("Sample Forms")) {
			System.out.println("Sample Forms feature available in the google page");
		}else
		{
			System.out.println("Feature is not available");
		}
		
//		if(driver.getPageSource().contains("Advertising")) {
//			System.out.println("Advertising feature available in the google page");
//		}else
//		{
//			System.out.println("Feature is not available");
//		}
//		
//		
		
		
		
		return driver;
	}
	
	
	public void insertUserName(String un) {
		WebElement uName = driver.findElement(By.name("user"));
		wait.until(ExpectedConditions.visibilityOf(uName));
		wUtils.waitForClickability(By.name("user"));
	}
	
	
	public  void insertPassword(String pw) {
		driver.findElement(By.name("pass")).sendKeys(pw);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("pass")));
		wUtils.waitForVisibility(By.name("pass"));
	}
	
	public  void clickSubmit() {
		WebElement submitButton = driver.findElement(By.name("btnSubmit"));
		wait.until(ExpectedConditions.elementToBeClickable(submitButton));
		wUtils.waitForClickability(submitButton);
	}
	
	
	
	//Closing Browser
	public static  void closeBrowser() {
		if(driver!=null) {
			driver.close();
		}
	}
	
	
	
	
	
	
	
	
}
