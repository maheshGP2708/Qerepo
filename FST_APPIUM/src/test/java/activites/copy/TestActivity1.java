package activites.copy;
import static org.testng.Assert.assertEquals;

import java.io.File;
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

public class TestActivity1 {



	
		AppiumDriver driver;
		WebDriverWait wait;
		
		@BeforeClass
		public void SetUP() throws MalformedURLException, URISyntaxException {
			
			//create file object for APK file
			File testApp=new File("src/test/resources/Calculator.apk");
			//define the desired 
			UiAutomator2Options Options = new UiAutomator2Options();
			Options.setPlatformName("android");
			Options.setAutomationName("UiAutomator2");
			Options.setApp(testApp.getAbsolutePath());
			//set the appium server url
			URL serverUrl = new URI("http://127.0.0.1:4723").toURL();
			
			//Initialize driver
			driver = new AndroidDriver(serverUrl,Options); 
			
			//initalize driver wait 
			wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			
//			
//			For IOS:
//				// App to test
//				File testIosApp = new File("src/test/resources/Calculator.ipa");
//				// Desired Capabilities for IOS
//				XCUITestOptions options = new XCUITestOptions();
//				options.setPlatformName("ios");
//				options.setAutomationName("XCUITest");
//				options.setApp(testIosApp.getAbsolutePath());
	//
//				// Initialize driver
//				driver = new IOSDriver(serverUrl, options);
		}
			@Test
			public void testMethod() {
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_7")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/op_mul")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_9")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/eq")).click();
				
				String result = driver.findElement(AppiumBy.id("result_final")).getText();
				
				assertEquals(result,"63");
			}
			
			@Test(priority=1)
			public void testMethod1() {
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_8")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/op_mul")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_8")).click();
				driver.findElement(AppiumBy.id("com.google.android.calculator:id/eq")).click();
				
				String result = driver.findElement(AppiumBy.id("result_final")).getText();
				
				assertEquals(result,"64");
			}
			
			@AfterClass
			public void tearDown() {
				driver.quit();
			}
			
		
		
	}




