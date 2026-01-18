package Assertion;


import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import org.testng.annotations.Test;

public class Methods {

@Test

public void hardAssert() {
	String expected_data ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	String actual_data = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	assertEquals(actual_data,expected_data,"both are not equal");
	System.out.println("both are equal");
	
	assertNotEquals(actual_data,expected_data,"both are equal");
	System.out.println("both are not equal");
}

}
