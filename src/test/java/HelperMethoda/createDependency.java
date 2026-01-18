package HelperMethoda;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class createDependency {
	
	@Test(priority = 1,dependsOnMethods = "mi")		
	public void Rcb() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.royalchallengers.com/");
			driver.quit();
			
		}

	@Test(priority = 2,timeOut=1000)
	public void mi() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com/");
		driver.quit();
		//the fail() method is used to explicitly mark a test case as failed—even if no exception occurred naturally.
		fail("it is fail");
		
		
	}

	@Test(priority = 0)
	public void csk() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.quit();
		
	}


	} 

	


