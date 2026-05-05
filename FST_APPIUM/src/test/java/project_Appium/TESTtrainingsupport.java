package project_Appium;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import activites.ActionBase;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class TESTtrainingsupport {
	AppiumDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() throws MalformedURLException, URISyntaxException {
		// Define the desired capabilities/options
		UiAutomator2Options options = new UiAutomator2Options();
		options.setPlatformName("android");
		options.setAutomationName("UiAutomator2");
		// To launch an app on Android
		options.setAppPackage("com.android.chrome");
		options.setAppActivity("com.google.android.apps.chrome.Main");
		// To prevent reset
		options.noReset();
		// Set the Appium server URL
		URL serverUrl = new URI("http://127.0.0.1:4723").toURL();

		// Initialize driver
		driver = new AndroidDriver(serverUrl, options);
		// Initialize wait
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}

	@Test
	public void testHomepage() {
		// Open a page
		driver.get("https://training-support.net/webelements");

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"WebElements\"]")));
		Dimension dims = driver.manage().window().getSize();
		Point starts = new Point((int) (0.45 * dims.getWidth()), (int) (0.82 * dims.getHeight()));
		Point end = new Point((int) (0.45 * dims.getWidth()), (int) (0.42 * dims.getHeight()));
		new ActionBase().doSwipe(driver, 100, starts, end);

		wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("//android.view.View[@content-desc=\"To-Do List Elements get added at runtime!\"]")))
				.click();
		//add task1
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("//android.widget.EditText[@resource-id=\"todo-input\"]")))
				.sendKeys("Add list to item");
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"todo-add\"]")).click();
		//task2
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("//android.widget.EditText[@resource-id=\"todo-input\"]")))
				.sendKeys("items add");
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"todo-add\"]")).click();
		//task3
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("//android.widget.EditText[@resource-id=\"todo-input\"]")))
				.sendKeys("remove all elemsts");
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"todo-add\"]")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ListView/android.view.View[1]/android.view.View/android.widget.CheckBox"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ListView/android.view.View[2]/android.view.View/android.widget.CheckBox"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ListView/android.view.View[3]/android.view.View/android.widget.CheckBox"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ListView/android.view.View[4]/android.view.View/android.widget.CheckBox"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ListView/android.view.View[5]/android.view.View/android.widget.CheckBox"))).click();
		
		String text = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Buy Milk\"]")).getText();
		
	}
}
