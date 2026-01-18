package TestCase;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;

@Listeners(com.crm.Listeners.WithScreenShot.class)

public class Home extends HomePageBase{
	@Test
	
	public void tc_0008() throws InterruptedException {
		Thread.sleep(3000);
		Reporter.log("i am tc_0008",true);
		fail();
		
	}

}
