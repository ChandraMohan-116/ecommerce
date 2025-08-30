package eComomercePackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseOperations {
	
	static ChromeDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();  
	    options.addArguments("--incognito");
	    options.addArguments("--start-maximized");
	    driver = new ChromeDriver(options);
	    
	    
	    
	    
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
       

        // Click button to trigger alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        Thread.sleep(3000);
        alert.accept();

        //Cancel Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert alert1 = driver.switchTo().alert();
        System.out.println(alert1.getText());
	    alert1.dismiss();
	    
	    //Prompt Alert
	    driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
	    Alert pAlert = driver.switchTo().alert();
	    System.out.println(pAlert.getText());
	    pAlert.sendKeys("Wipro Training");
	    pAlert.accept();
	    
	    
//	    
//	    driver.get("https://www.google.com/");
//
//	    WebElement searchBox = driver.findElement(By.name("q"));
//	    searchBox.sendKeys("Selenium Automation",Keys.ENTER);
//	    
//	    Actions actions = new Actions(driver);
//	    actions.moveToElement(searchBox).click().sendKeys("Selenium Actions example")
//	           .sendKeys(Keys.ENTER)
//	           .perform();
//
//	    driver.quit();


	    
	  
//	    Drag and Drop Example
	  
//	    driver.get("https://jqueryui.com/droppable/");
//
//	    driver.switchTo().frame(0);
//	    WebElement source = driver.findElement(By.id("draggable"));
//	    WebElement target = driver.findElement(By.id("droppable"));
//
//	    Actions actions = new Actions(driver);
//	    actions.dragAndDrop(source, target).perform();
//
////	    driver.switchTo().defaultContent();
//	    
//	    driver.quit();

	    
	   
		
//	    driver.get("https://www.amazon.in/b/?_encoding=UTF8&node=1389375031&ref_=sv_top_elec_mega_3");
//	    
//	    WebElement element = driver.findElement(By.xpath("//*[contains(text(),' TV & Home Entertainment')]"));
//	    Actions actions = new Actions(driver);
//	    actions.moveToElement(element).perform();
//	    
//	    WebElement samsungElement = driver.findElement(By.xpath("//a[contains(text(),'Samsung ')]"));
//	    actions.moveToElement(samsungElement).perform();
//	    actions.click(samsungElement).perform();
//	    driver.navigate().back();
//	    Thread.sleep(3000);
//	    
//	    WebElement element1 = driver.findElement(By.xpath("//*[contains(text(),' TV & Home Entertainment')]"));
//		  
//	    actions.moveToElement(element1).perform();
//	    WebElement bplElement = driver.findElement(By.xpath("//a[contains(text(),'BPL')]"));
//	    actions.moveToElement(bplElement).perform();
//	    actions.click(bplElement).perform();
//	    Thread.sleep(3000);
	    
	}

}
