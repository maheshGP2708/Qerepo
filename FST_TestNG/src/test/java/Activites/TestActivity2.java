package Activites;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestActivity2 {
	// Declare the object
	WebDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() {
		// Initialize the objects
		driver = new FirefoxDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Open the page
		driver.get("https://training-support.net/webelements/login-form");
	}

	@Test(priority=1)
	public void verifyPageTitle() {
		// Assert page title
		assertEquals(driver.getTitle(), "Selenium: Login Form");
	}

	@Test(priority=2)
	public void InvalidLogin() {
		// locate the username feild with invaild username
		driver.findElement(By.id("username")).sendKeys("Aadmin");
		// locate the password feilds with invalid pasword
		driver.findElement(By.id("password")).sendKeys("pass");
		// locate the submit button to click
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		// Assert erros
		String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("subheading"))).getText();

		assertEquals(message,"Invalid credentials");
	}

	@Test(priority=3)
	public void vaildLogin() {
		// clear
		driver.findElement(By.id("username")).clear();
		driver.findElement(By.id("password")).clear();
		// locate vaild username
		driver.findElement(By.id("username")).sendKeys("admin");
		// loacte vaild password
		driver.findElement(By.id("password")).sendKeys("password");
		// locate submit butn click
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		// Assert the login success
		String message = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Welcome Back, Admin!']")))
				.getText();

		// assertion to check
		assertEquals(message, "Welcome Back, Admin!");

	}

	@AfterClass
	public void tearDown() {
		// Close the browser
		driver.quit();
	}
}
