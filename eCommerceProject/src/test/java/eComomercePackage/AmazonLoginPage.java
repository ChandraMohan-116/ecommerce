package eComomercePackage;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonLoginPage {

	static String expHeader = "Looks like you are new to Amazon";
	
//	@Before @After @Test
	
	
	@Test
	public void verifyAmazonLoginPage() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("nav-link-accountList")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("ap_email_login")).sendKeys("nagaraju.kodavalla009@gmail.com");
		
		driver.findElement(By.className("a-button-input")).click();
		
		String header = driver.findElement(By.xpath("//h1[contains(@class, 'a-size-medium-plus')]")).getText();
		
		if(expHeader.equals(header)) {
			System.out.println("Header is verified"+"\t"+header);
		}else
		{
			System.out.println("Failed to verified");
		}
		
		
		
		Thread.sleep(2000);
		
		driver.close();
		
		
	}

}
