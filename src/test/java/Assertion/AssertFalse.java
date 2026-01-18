package Assertion;



import static org.testng.Assert.assertFalse;

import org.testng.annotations.Test;

public class AssertFalse {
	@Test

	public void hardAssert() {
		
		int a=12,b=10;
		assertFalse(a==b,"a and b is same");
		System.out.println("a and b is not same ");
		
	}

}
