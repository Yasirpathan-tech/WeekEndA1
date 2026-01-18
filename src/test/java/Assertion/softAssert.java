package Assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(com.crm.Listeners.Sample.class)

public class softAssert {
@Test
public void softAsserts() {
	String expected_url="https://www.myntra.com/";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(expected_url);
	SoftAssert soft = new SoftAssert();
	soft.assertEquals(driver.getCurrentUrl(), expected_url,"i m not in my targeted page");
	Actions act = new Actions(driver);
	WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
	act.moveToElement(men).perform();
	WebElement jackets = driver.findElement(By.xpath("//a[text()='jackets' and @data-reactid='41']"));
	soft.assertTrue(jackets.isDisplayed(),"jackets is not displayed");
	driver.close();
	soft.assertAll();
	
}

}
