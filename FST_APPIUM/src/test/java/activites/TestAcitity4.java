package activites;

import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class TestAcitity4 {

    AppiumDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.android.chrome");
        options.setAppActivity("com.google.android.apps.chrome.Main");
        options.noReset();

        driver = new AndroidDriver(
                new URL(new URI("http://127.0.0.1:4723").toString()), options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testSwipeUsingPercentage() {

        driver.get("https://training-support.net/webelements/sliders/");

        // Get screen size
        Dimension size = driver.manage().window().getSize();

        // ✅ Start point (20%, 72%)
        int startX = (int) (size.getWidth() * 0.20);
        int startY = (int) (size.getHeight() * 0.72);

        // ✅ End point (66%, 72%)
        int endX = (int) (size.getWidth() * 0.66);
        int endY = (int) (size.getHeight() * 0.72);

        Point start = new Point(startX, startY);
        Point end = new Point(endX, endY);

        // Perform swipe
        new ActionBase().doSwipe(driver, 500, start, end);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}