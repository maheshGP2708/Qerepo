package examples;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class FirstTest {
	AppiumDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void SetUP() throws MalformedURLException, URISyntaxException {
		
		//create file object for APK file
		File testApp=new File("/FST_APPIUM/src/test/resources/Calculator.apk");
		//define the desired 
		UiAutomator2Options Options = new UiAutomator2Options();
		Options.setPlatformName("android");
		Options.setAutomationName("UiAutomator2");
		Options.setApp(testApp.getAbsolutePath());
		//set the appium server url
		URL serverUrl = new URI("https://127.0.0.1:4723").toURL();
		
		//Initialize driver
		driver = new AndroidDriver(serverUrl,Options); 
		
		//initalize driver wait 
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
//		
//		For IOS:
//			// App to test
//			File testIosApp = new File("src/test/resources/Calculator.ipa");
//			// Desired Capabilities for IOS
//			XCUITestOptions options = new XCUITestOptions();
//			options.setPlatformName("ios");
//			options.setAutomationName("XCUITest");
//			options.setApp(testIosApp.getAbsolutePath());
//
//			// Initialize driver
//			driver = new IOSDriver(serverUrl, options);
		

		@AfterClass
		public void tearDown() {
			driver.close();
		}
	
	}
}
