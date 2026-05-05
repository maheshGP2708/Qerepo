package activites.copy;

import static org.testng.Assert.assertEquals;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class TestActivity2 {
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
		driver.get("https://training-support.net");
		// Verify homepage title
		String pageHeading = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Training Support']"))
				.getText();
		assertEquals(pageHeading, "Training Support");

		// Locate and tap the About Us link
		driver.findElement(AppiumBy.accessibilityId("About Us")).click();
		// Verify About page title
		pageHeading = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='About Us']"))
				.getText();
		assertEquals(pageHeading, "About Us");
	}

	@AfterClass
	public void tearDown() {
		// Close the app
		driver.quit();
	}
}
