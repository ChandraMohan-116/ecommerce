package testNGExamples;

import org.testng.annotations.Test;

import baseClass.AppBase;

public class OrangeHRMForgetYourPassword {
	
	
	
	
	@Test(groups="gTest")
	public void groupTest1() {
		 
		 System.out.println("groupTest1");
	     
	}
	
	
	@Test(groups="gTest")
	public void groupTest2() {
		 
		 System.out.println("groupTest2");
	     
	}
	
	
	@Test(dependsOnGroups= {"gTest"})
	public void runGroupTests() {
		System.out.println("run group test cases");
	}
	
	
	@Test(dependsOnMethods= {"methodTest1","methodTest2","methodTest3"})
	public void runMethodsTest() {
		System.out.println("Execute test cases using methods");
	}
	
	@Test
	public void methodTest1() {
		 
		 System.out.println("methodTest1");
	     
	}
	
	
	@Test
	public void methodTest2() {
		 
		 System.out.println("methodTest2");
	     
	}
	
	
	@Test
	public void methodTest3() {
		 
		 System.out.println("methodTest3");
	     
	}
	
}

