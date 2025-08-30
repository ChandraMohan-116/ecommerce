package eComomercePackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CountryDropdownCount {
		   
			
			public static void main(String[] args) throws InterruptedException {
//		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
				WebDriverManager.chromedriver().setup();
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://www.mycontactform.com/samples/registration.php"); // replace with actual URL
		        driver.manage().window().maximize();

		        // Locate the dropdown
		        WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='q[15]']"));
		        
		        // Create Select object
		        Select select = new Select(countryDropdown);
		        String defaultOption = select.getFirstSelectedOption().getText();
		        System.out.println("Default selected option is: " + defaultOption);
		        
//		        select.selectByValue("China");
		        select.selectByIndex(6);
//		        select.selectByVisibleText("Japan");
		        Thread.sleep(5000);

		        // Get all options
		        List<WebElement> allOptions = select.getOptions();
		        // Print total count
		        System.out.println("Total countries in list: " + allOptions.size());
		       
		        // Print all country names
		        for (WebElement option : allOptions) {
		        	
		            System.out.println(option.getText());
		            
		            if(option.getText().contains("India")) {
		            	System.out.println("India is available");
		            	break;
		            }else
		            {
		            	continue;
		            }
		            
		            
		        }

		        driver.quit();
		    }
		

		
		
	}


