package eComomercePackage;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import driverFactory.BrowserFactory;

public class TestCase2 {
	

	static String baseUrl = "https://www.google.com/";
	static String actTitle = "Google";

	String[] multiBrowser = {"chrome","firefox","edge"};
	
	@Test
		public void testMainPage()  {
	        
		
		for(int i=0;i<multiBrowser.length;i++) {
		
		BrowserFactory.startBrowser(multiBrowser[i]);
			
		BrowserFactory.closeBrowser();
			
	
		}
			
		}		
			
			
			
			
			
			
	    	
// 		WebDriverManager.edgedriver().setup();
// 		
// 		WebDriver driver = new EdgeDriver();
//		
//		//Launch browser
//		driver.get(expUrl);
//		
//		//Maximize browser
//		driver.manage().window().maximize();
//		
//		//wait some time
//		Thread.sleep(3000);
//		
//		//Refresh Browser
//		driver.navigate().refresh();
//		
//		//Print run time page title
//		String pageTitle = driver.getTitle();
//		System.out.println(pageTitle);
//		
//		//validating page title
//		if(actTitle.equals(pageTitle)) {
//			System.out.println("Page title is matching" + pageTitle);
//		}else
//		{
//			System.out.println("Failed to match title" + actTitle);
//		}
//		
//		
//		
//		//print Run time url
//		String actUrl = driver.getCurrentUrl();
//		System.out.println(actUrl);
//		
//		//validating page url
//		if(expUrl.equals(actUrl)) {
//			System.out.println("URL is verified");
//		}else
//		{
//			System.out.println("Does not verified");
//		}
//		
//		
//		Thread.sleep(3000);
//		
//		
//		if(driver.getPageSource().contains("Business")) {
//			System.out.println("Business feature available in the google page");
//		}else
//		{
//			System.out.println("Feature is not available");
//		}
//		
//		if(driver.getPageSource().contains("Advertising")) {
//			System.out.println("Advertising feature available in the google page");
//		}else
//		{
//			System.out.println("Feature is not available");
//		}
//		
//		
//		
//		
//		
//		//close browser
//		driver.close();
//		
//	}

}
     
     
     
 

