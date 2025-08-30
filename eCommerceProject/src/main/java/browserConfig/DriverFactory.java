package browserConfig;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	static  WebDriver webDriver = null;

    // ThreadLocal to handle parallel execution safely
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void launchBrowser(String browser, String url) {
       

        if (browser.equalsIgnoreCase("chrome")) {
        		WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();  
		    options.addArguments("--incognito");
		    options.addArguments("--start-maximized");
		    webDriver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
//        	WebDriverManager.firefoxdriver().setup();
        	webDriver = new FirefoxDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

//        webDriver.manage().window().maximize();
        webDriver.get(url);
        
        if(url.equals(webDriver.getCurrentUrl())){
        	System.out.println("URL is matching");
        }else
        {
        	System.out.println("Fails to match");
        }
        

        driver.set(webDriver);  // set driver in ThreadLocal
    }

    public static void quitBrowser() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
