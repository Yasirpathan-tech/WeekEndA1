package Assertion;



import static org.testng.Assert.assertNotNull;

import org.testng.annotations.Test;

public class AssertNotNull {
	@Test

	public void hardAssert() {
		
		//int a=12,b=10;
		String str = null;
		assertNotNull(str,"str is null");
		System.out.println("str is not null ");
		
	}


}
