package TestCase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class OrangeHrm {

    WebDriver driver;
    WebDriverWait wait;
    String adminUserName = "TestAdmin02";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Test(priority = 1)
    public void loginToOrangeHRM() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .sendKeys("Admin");

        driver.findElement(By.name("password"))
                .sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
                "Login unsuccessful");
    }

    @Test(priority = 2)
    public void addAdminUser() {

        // Click Admin menu
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Admin']"))).click();

        // Click Add button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()=' Add ']"))).click();

        // Select User Role
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[text()='User Role']/following::div[1]"))).click();
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // Employee Name
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
                .sendKeys("Paul Collings");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Paul Collings']"))).click();

        // Status
        driver.findElement(By.xpath("//label[text()='Status']/following::div[1]")).click();
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        // Username
        driver.findElement(By.xpath("//label[text()='Username']/following::input[1]"))
                .sendKeys(adminUserName);

        // Password
        driver.findElement(By.xpath("//label[text()='Password']/following::input[1]"))
                .sendKeys("Admin@123");

        // Confirm Password
        driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]"))
                .sendKeys("Admin@123");

        // Save
        driver.findElement(By.xpath("//button[text()=' Save ']")).click();
    }

    @Test(priority = 3)
    public void verifyAdminUser() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='oxd-table-body']")));

        List<WebElement> userList = driver.findElements(
                By.xpath("//div[@class='oxd-table-body']//div[@role='row']//div[2]"));

        boolean isUserPresent = false;

        for (WebElement user : userList) {
            if (user.getText().equals(adminUserName)) {
                isUserPresent = true;
                break;
            }
        }

        Assert.assertTrue(isUserPresent, "Admin user not found in table");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}



