package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	public static void main(String[] args) {
		System.out.println("Power of Automation");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.db.com/what-we-do/products-and-services/dws?language_id=127");
		// TODO Auto-generated method stub

	}

}