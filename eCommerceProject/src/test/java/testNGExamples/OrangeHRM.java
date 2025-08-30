package testNGExamples;

import org.testng.annotations.Test;

public class OrangeHRM  {
	
	
	//TestNG attributes
	
	  	
  @Test(enabled=true,description = "This is gorilla Test",priority=1,invocationCount=5,invocationTimeOut=5)
  public void gorrillaTest() {
	  
	 System.out.println("gorilla Test execution");
	   
  }
    
  @Test(priority=2,groups="cTest")
  public void catTest() {

	  System.out.println("catTest");
	     
	    
	     
  }
  
  @Test(priority=3,groups="aTest")
  public void appleTest()  {

	  System.out.println("appleTest");
	     
	    
	     
  }
  
  
  @Test(priority=4,groups="bTest")
  public void bulletTest()  {

	  System.out.println("bulletTest");
	     
  }
  
  @Test(dependsOnGroups= {"cTest","aTest","bTest"})
  public void runGroupTest() {
	  System.out.println("Executing group test cases");
  }
  
  
  @Test(priority=5)
  public void frogTest()  {

	  System.out.println("frogTest");
	     
	    
	     
  }
  
  
  @Test
  public void monkeyTest()  {

	  System.out.println("monkeyTest");
	    
  }
  
  @Test(dependsOnMethods= {"monkeyTest","frogTest"})
  public void runDependsOnMethodsTest() {
	  System.out.println("Run depends on methods");
  }
  
  
  
}
