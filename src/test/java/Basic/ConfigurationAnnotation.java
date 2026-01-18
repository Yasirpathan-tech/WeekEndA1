package Basic;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
@BeforeSuite
public void beforeSuite() {
	System.out.println("BeforeSuite");
	}
@BeforeTest
public void beforeTest() {
	System.out.println("BeforeTest");
	}
@BeforeClass
public void beforeClass() {
	System.out.println("BeforeClass");
	}
@BeforeSuite
public void beforeMethod() {
	System.out.println("BeforeMethod");
	}
@Test
public void main() {
	System.out.println("i m main1");
}
@Test
public void main1() {
	System.out.println("i m main2");
}
@AfterMethod
public void afterMethod() {
	System.out.println("AfterMethod");
	}
@org.testng.annotations.AfterClass
public void AfterClass() {
	System.out.println("AfterClass");
	}
@org.testng.annotations.AfterTest
public void AfterTest() {
	System.out.println("AfterTest");
	}
@org.testng.annotations.AfterSuite
public void AfterSuite() {
	System.out.println("AfterSuite");
	}
}
