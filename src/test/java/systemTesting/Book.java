package systemTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Book {

	@Test(groups = "smoke")
	public  void tc_009() throws InterruptedException {
		System.out.println("tc_009");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}

	@Test(groups = "smoke")
	public  void tc_010() throws InterruptedException {
		System.out.println("tc_010");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
	}
	
	@Test(groups = "functional")
	public  void tc_011() throws InterruptedException {
		System.out.println("tc_011");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.quit();
		
	}

}
