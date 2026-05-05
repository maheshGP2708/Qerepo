package activites.copy;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class TestAcitity4 {
//All fuctuoins 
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
	public void test75Percent() {
		WebElement seekBar = driver.findElement(AppiumBy.xpath("//android.widget.SeekBar[@resource-id=\"volume\"]"));
		
		Dimension dims =driver.manage().window().getSize();
		//calculate the start and end
		Point start = new Point((int)(0.5*dims.getWidth()),(int)(0.72*dims.getWidth()));
		Point end = new Point((int)(0.67*dims.getWidth()),(int)(0.72*dims.getWidth()));
		
		new ActionBase().doSwipe(driver, 2000, start, end);
		
		String 
		
		
	}

	@AfterClass
	public void tearDown() {
		// Close the app
		driver.quit();
	}
}
