package systemTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class shoppingCart {

	@Test(groups = "smoke")
	public  void tc_014() throws InterruptedException {
		System.out.println("tc_014");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}

	@Test(groups = "smoke")
	public  void tc_015() throws InterruptedException {
		System.out.println("tc_015");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}
	
	@Test(groups = "functional")
	public  void tc_016() throws InterruptedException {
		System.out.println("tc_016");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
		
	}

}
