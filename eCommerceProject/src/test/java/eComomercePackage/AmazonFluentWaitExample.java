package eComomercePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class AmazonFluentWaitExample {

    public static void main(String[] args) {
        // Set path to chromedriver if not in system PATH
    	WebDriverManager.chromedriver().setup();
    	WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.in");

        // FluentWait instance with timeout of 30 sec, polling every 2 sec
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        // Wait for the search box to be present
        WebElement searchBox = wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.id("twotabsearchtextbox"));
            }
        });

        searchBox.sendKeys("wireless headphones");
        searchBox.submit();
        
     
        // Wait for results to load (e.g., first result title)
        WebElement firstResult = wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']"));
            }
        });

        System.out.println("First result is displayed: " + firstResult.isDisplayed());

        // Cleanup
        driver.quit();
    }
}



