package eComomercePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxAndRadioButton {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.mycontactform.com/samples.php"); // replace with actual URL
        driver.manage().window().maximize();
        
//        WebElement marketingChk = driver.findElement(By.xpath("//input[@value='0']"));
//        if(marketingChk.isEnabled()) {
//        	marketingChk.click();
//        	System.out.println("Checkbox selected");
//        }else
//        {
//        	System.out.println("Failes to select");
//        }
//        
//        Thread.sleep(3000);
//        
//       WebElement radioCheck =  driver.findElement(By.xpath("//input[@value='First Option']"));
//        if(radioCheck.isEnabled()) {
//        	radioCheck.click();
//        System.out.println("RadioButton checked");	
//        }else
//        {
//        	System.out.println("Failes check");
//        }
        
        
        WebElement fCheckBox = driver.findElement(By.xpath("//input[@value='First Check Box']"));
        if(fCheckBox.isEnabled()) {
        	fCheckBox.click();
        System.out.println("First Option checked");	
        }else
        {
        	
        	System.out.println("Failes to check");
        }
        
        
        
        
        
        
        driver.close();
        
        
        
        
		
		
	}

	}

	
