package Assertion;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class AssertTrue {

@Test

public void hardAssert() {
	
	int a=10,b=10;
	assertTrue(a==b,"a and b is not same");
	System.out.println("a and b is same ");
	
}
}
