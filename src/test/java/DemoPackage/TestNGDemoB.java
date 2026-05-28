package DemoPackage;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemoB {

	@BeforeSuite
	public void demoBeforeSuite() {

		System.out.println("this is setup Before Suite 1");
	}

	@AfterSuite
	public void demoAfterSuite() {

		System.out.println("this is setup After Suite 1");
	}


	@BeforeTest
	public void demoBeforeTest() {

		System.out.println("this is setup Before Test 1");
	}

	@AfterTest
	public void demoAfterTest() {

		System.out.println("this is setup After Test 1");
	}

	@BeforeClass
	public void demoBeforeClass() {

		System.out.println("this is setup Before Class 1");
	}

	@AfterClass
	public void demoAfterClass() {

		System.out.println("this is setup After Class 1");
	}

	@BeforeMethod
	public void demoBeforeMethod() {

		System.out.println("this is setup Before method 1");
	}

	@AfterMethod
	public void demoAftherMethod() {

		System.out.println("this is setup After method 1");
	}

	@Test(priority=1)
	public void demoMethod1() {

		System.out.println("this is setup method 1");
	}

	@Test(priority=2)
	public void demoMethod2() {
		System.out.println("this is demo setup method 2");
	}

	@Test
	public void A() {
		System.out.println("this is demo A method ");
	}
}
