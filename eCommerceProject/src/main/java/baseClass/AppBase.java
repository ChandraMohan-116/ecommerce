package baseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AppBase {
	
	WebDriver driver;
	
	@BeforeTest
	public void startBrowser() throws InterruptedException {
	 	WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();  
		    options.addArguments("--incognito");
		    options.addArguments("--start-maximized");
		     driver = new ChromeDriver(options);
		  
		     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		     Thread.sleep(5000);
	}
	
	
	@BeforeMethod
	public void getHrmVersion() {
		
		WebElement version = driver.findElement(By.xpath("//div[@class='orangehrm-copyright-wrapper']/p[1]"));
		if(version.isDisplayed()) {
			System.out.println(version.getText());
		}
		
	}
	
	
	@AfterTest
	  public void tearDown() {
		  if(driver!=null) {
			  driver.close();
		  }
	  }
	  
	
	
	

}
