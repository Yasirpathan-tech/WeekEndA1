package Assertion;



import static org.testng.Assert.assertNull;

import org.testng.annotations.Test;

public class AssertNull {
	@Test

	public void hardAssert() {
		
		//int a=12,b=10;
		String str = null;
		assertNull(str,"str is not null");
		System.out.println("str is null ");
		
	}

}
