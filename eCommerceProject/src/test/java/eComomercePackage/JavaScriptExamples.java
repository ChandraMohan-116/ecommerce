package eComomercePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaScriptExamples {

	static ChromeDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();  
	    options.addArguments("--incognito");
	    options.addArguments("--start-maximized");
	    driver = new ChromeDriver(options);
		
	    //Scroll Down / Up
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    driver.get("https://www.amazon.in/b/?_encoding=UTF8&node=1389375031&ref_=sv_top_elec_mega_3");
       
	    // Scroll down by 500 pixels
//        js.executeScript("window.scrollBy(0, 500);");
//        Thread.sleep(1000);
	    WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Press Releases')]"));
        
//	    Scroll to an Element
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	    Thread.sleep(1000);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", element);
	    Thread.sleep(1000);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    
	    Thread.sleep(1000);
	   
	   
	    
	    // Scroll up by 500 pixels
//        js.executeScript("window.scrollBy(0, -500);");
        Thread.sleep(1000);

//        driver.quit();
    }

	    

	}


