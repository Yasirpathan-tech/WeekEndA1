package systemTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HomePage {
	
@Test(groups = "integration")
public  void tc_007() throws InterruptedException {
	System.out.println("tc_007");
	WebDriver driver = new ChromeDriver();
	Thread.sleep(1000);
	driver.quit();
}

@Test(groups = "integration")
public  void tc_008() throws InterruptedException {
	System.out.println("tc_008");
	WebDriver driver = new ChromeDriver();
	Thread.sleep(1000);
	driver.quit();
}
}
