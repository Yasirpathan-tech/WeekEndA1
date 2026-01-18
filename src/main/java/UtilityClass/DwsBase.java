package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsBase {
	public static ChromeDriver driver=null;
    @BeforeClass
	public static void precondition() {
    	String browser = "chrome";
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		// TODO Auto-generated method stub

	}

    @BeforeMethod
public static void login( ) {
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("admin02@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Admin02");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
}

@AfterMethod
public static void logout() {
	driver.findElement(By.className("ico-logout")).click();
}

@AfterClass
public static void postCondition() {
	driver.quit();
}
	
	
	

}
