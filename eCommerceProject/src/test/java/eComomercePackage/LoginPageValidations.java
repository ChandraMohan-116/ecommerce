package eComomercePackage;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageValidations {
	
	
	static WebDriver driver;
	
	
	public static void main(String[] args) throws InterruptedException {
	
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	        
	        try {
	            driver.get("https://www.makemytrip.com/");
	            System.out.println("Page loaded successfully!");
	        } catch (Exception e) {
	            System.out.println("Page did not load within the specified time.");
	        }

	        
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			

	        // This will wait up to 10 seconds before throwing NoSuchElementException
	        WebElement element = driver.findElement(By.xpath("//h1"));
	        System.out.println("Element text: " + element.getText());
	       
	        
	        WebElement element1 = driver.findElement(By.xpath("//input"));
	        System.out.println("Element text: " + element.getText());
	        
	        
	        WebElement element2 = driver.findElement(By.xpath("//input2"));
	        System.out.println("Element text: " + element.getText());
	        
	        
	        
	        driver.quit();
	    }
	
	}
	

	
	
	
	
	
	
	
	
	


