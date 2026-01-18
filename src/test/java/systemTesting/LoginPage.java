package systemTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPage {
	
	@Test(groups = "smoke")
	public  void tc_004() throws InterruptedException {
		System.out.println("tc_004");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}

	@Test(groups = "smoke")
	public  void tc_005() throws InterruptedException {
		System.out.println("tc_005");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}
	
	@Test(groups = "functional")
	public  void tc_006() throws InterruptedException {
		System.out.println("tc_006");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
		
	}
}
