package appUtils;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import appPageObjects.LoginPageObjects;
import appUtils.TextboxUtil.TextboxException;
import browserConfig.DriverFactory;

public class proUtils {
	
	
	
	private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(proUtils.class);
    

    // default constructor uses 10s wait
    public proUtils(WebDriver driver) {
        this(driver, Duration.ofSeconds(10));
    }
    
    
    public proUtils(WebDriver driver, Duration timeout) {
        if (driver == null) throw new IllegalArgumentException("WebDriver cannot be null");
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }
    
    private WebElement waitUntilVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new TextboxException("Element not visible within timeout: " + locator, e);
        } catch (NoSuchElementException e) {
            throw new TextboxException("Element not found: " + locator, e);
        }
    }

    private WebElement waitUntilClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            throw new TextboxException("Element not clickable within timeout: " + locator, e);
        }
    }
    
    
    
    public boolean isTextBoxVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            System.out.println("Textbox not visible: " + e.getMessage());
            return false;
        }
    }

    /**
     * Waits until textbox is clickable (enabled)
     */
    public boolean isTextBoxEnabled(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return element.isEnabled();
        } catch (Exception e) {
            System.out.println("Textbox not enabled: " + e.getMessage());
            return false;
        }
    }

    /**
     * Validates if textbox contains text
     */
    public boolean hasText(WebElement element) {
        try {
            String value = element.getAttribute("value");
            return value != null && !value.trim().isEmpty();
        } catch (Exception e) {
            System.out.println("Textbox text check failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clear and type text into textbox with validation
     */
    public void enterText(WebElement element, String text) {
        if (isTextBoxVisible(element) && isTextBoxEnabled(element)) {
            element.clear();
            element.sendKeys(text);
            System.out.println("Entered text: " + text);
            logger.info("Entered text: " + text);
        } else {
            throw new RuntimeException("Textbox is not ready for input");
        }
    }

    /**
     * Get placeholder (if present)
     */
    public String getPlaceholder(WebElement element) {
        return element.getAttribute("placeholder");
    }
    
    
    public boolean isEnabled(By locator) {
        try {
            WebElement ele = waitUntilVisible(locator);
            return ele.isEnabled();
        } catch (TextboxException e) {
            return false;
        }
    
    
    }
  
    
    public void clickButton(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            System.out.println("Clicked on button: " + element.getText());
        } catch (Exception e) {
            throw new RuntimeException("Failed to click button: " + e.getMessage());
        }
    }
    
    public void highlightAndClick(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
            js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red; background: yellow;');", element);
            Thread.sleep(500);
            clickButton(element);
        } catch (Exception e) {
            throw new RuntimeException("Failed to highlight and click button: " + e.getMessage());
        }
    }
    
    
    //Highlighting element
    public void highlightElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            // Save original style
            String originalStyle = element.getAttribute("style");

            // Apply highlight
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);",
                    element, "border: 2px solid red; background: yellow;");

            // Pause to see effect
            Thread.sleep(500);

            // Revert back to original style
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);",
                    element, originalStyle);
            logger.info("Element highlighted"+originalStyle);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    

}
