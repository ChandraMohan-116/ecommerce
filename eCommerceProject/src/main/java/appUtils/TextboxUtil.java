package appUtils;



import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Textbox helper utilities for Selenium WebDriver.
 *
 * Features:
 * - Robust waits (visibility & clickable)
 * - Clear + set text with verification
 * - Validations (default value, max length, empty checks)
 * - Centralized exceptions for better error messages
 *
 * Usage:
 * TextboxUtil util = new TextboxUtil(driver, Duration.ofSeconds(10));
 * util.enterText(By.id("username"), "myUser");
 */
public class TextboxUtil {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // default constructor uses 10s wait
    public TextboxUtil(WebDriver driver) {
        this(driver, Duration.ofSeconds(10));
    }

    public TextboxUtil(WebDriver driver, Duration timeout) {
        if (driver == null) throw new IllegalArgumentException("WebDriver cannot be null");
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    /**
     * Custom runtime exception for textbox operations.
     */
    public static class TextboxException extends RuntimeException {
        public TextboxException(String message) { super(message); }
        public TextboxException(String message, Throwable cause) { super(message, cause); }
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

    /**
     * Sends text to a textbox (clears first). Verifies that the value was set.
     */
    public void enterText(By locator, String text) {
        if (text == null) throw new IllegalArgumentException("text cannot be null");
        try {
            WebElement ele = waitUntilClickable(locator);
            ele.clear();
            ele.sendKeys(text);
            // verify
            String actual = ele.getAttribute("value");
            if (actual == null) actual = ele.getText();
            if (!text.equals(actual)) {
                // sometimes typing is slow; attempt one retry
                ele.clear();
                ele.sendKeys(text);
                actual = ele.getAttribute("value");
                if (actual == null) actual = ele.getText();
                if (!text.equals(actual)) {
                    throw new TextboxException(String.format("Failed to set text. Expected: '%s' but was: '%s' (locator=%s)", text, actual, locator));
                }
            }
        } catch (StaleElementReferenceException e) {
            // retry once on stale element
            try {
                WebElement ele = waitUntilClickable(locator);
                ele.clear();
                ele.sendKeys(text);
            } catch (Exception ex) {
                throw new TextboxException("Stale element and retry failed for locator: " + locator, ex);
            }
        } catch (WebDriverException e) {
            throw new TextboxException("WebDriver error while entering text into: " + locator, e);
        }
    }

    /**
     * Appends text to the existing value.
     */
    public void appendText(By locator, String textToAppend) {
        if (textToAppend == null) throw new IllegalArgumentException("textToAppend cannot be null");
        try {
            WebElement ele = waitUntilClickable(locator);
            ele.sendKeys(textToAppend);
        } catch (Exception e) {
            throw new TextboxException("Failed to append text to: " + locator, e);
        }
    }

    /**
     * Clears the textbox.
     */
    public void clearText(By locator) {
        try {
            WebElement ele = waitUntilVisible(locator);
            ele.clear();
            // optional verify cleared
            String val = ele.getAttribute("value");
            if (val != null && !val.isEmpty()) {
                throw new TextboxException("Failed to clear textbox: " + locator + " (value='" + val + "')");
            }
        } catch (Exception e) {
            throw new TextboxException("Failed to clear text for: " + locator, e);
        }
    }

    /**
     * Returns the value attribute or text if attribute missing.
     */
    public String getText(By locator) {
        try {
            WebElement ele = waitUntilVisible(locator);
            String val = ele.getAttribute("value");
            return (val != null) ? val : ele.getText();
        } catch (Exception e) {
            throw new TextboxException("Failed to get text for: " + locator, e);
        }
    }

    /**
     * Validates that the textbox has the expected default value (before user interaction).
     */
    public boolean validateDefaultValue(By locator, String expected) {
        String actual = getText(locator);
        boolean ok = (actual == null) ? (expected == null) : actual.equals(expected);
        if (!ok) {
            throw new TextboxException(String.format("Default value mismatch for %s: expected='%s' but was='%s'", locator, expected, actual));
        }
        return true;
    }

    /**
     * Validates maximum length of the input element (by attribute maxlength or actual value length).
     */
    public boolean validateMaxLength(By locator, int expectedMax) {
        try {
            WebElement ele = waitUntilVisible(locator);
            String maxAttr = ele.getAttribute("maxlength");
            if (maxAttr != null && !maxAttr.isEmpty()) {
                try {
                    int max = Integer.parseInt(maxAttr);
                    if (max != expectedMax) {
                        throw new TextboxException(String.format("maxlength attribute mismatch for %s: expected=%d but was=%d", locator, expectedMax, max));
                    }
                    return true;
                } catch (NumberFormatException nfe) {
                    // fallthrough to check actual allowed behavior
                }
            }
            // fallback: try typing a long value and see truncated length
            StringBuilder longText = new StringBuilder();
            for (int i = 0; i < expectedMax + 5; i++) longText.append('A');
            clearText(locator);
            WebElement ele2 = waitUntilClickable(locator);
            ele2.sendKeys(longText.toString());
            String actual = ele2.getAttribute("value");
            if (actual == null) actual = ele2.getText();
            if (actual.length() > expectedMax) {
                throw new TextboxException(String.format("Input accepts more characters than expected for %s: expected max=%d but accepted=%d", locator, expectedMax, actual.length()));
            }
            return true;
        } catch (TextboxException e) {
            throw e;
        } catch (Exception e) {
            throw new TextboxException("Failed to validate maxlength for: " + locator, e);
        }
    }

    public boolean isDisplayed(By locator) {
        try {
            WebElement ele = waitUntilVisible(locator);
            return ele.isDisplayed();
        } catch (TextboxException e) {
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        try {
            WebElement ele = waitUntilVisible(locator);
            return ele.isEnabled();
        } catch (TextboxException e) {
            return false;
        }
    }

    /**
     * Safely gets an attribute value (returns null if attribute missing).
     */
    public String getAttribute(By locator, String attributeName) {
        try {
            WebElement ele = waitUntilVisible(locator);
            return ele.getAttribute(attributeName);
        } catch (Exception e) {
            throw new TextboxException("Failed to get attribute '" + attributeName + "' for: " + locator, e);
        }
    }

}

