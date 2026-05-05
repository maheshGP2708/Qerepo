package project_Appium;

import static org.testng.Assert.assertEquals;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import activites.ActionBase;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class TESTtodoListapp {
	AppiumDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() throws MalformedURLException, URISyntaxException {
		// Define the desired capabilities/options
		UiAutomator2Options options = new UiAutomator2Options();
		options.setPlatformName("android");
		options.setAutomationName("UiAutomator2");
		// To launch an app on Android
		options.setAppPackage("com.app.todolist");
		options.setAppActivity("com.app.todolist.view.SplashActivity");
		// To prevent reset
		options.setNoReset(false);
		// Set the Appium server URL
		URL serverUrl = new URI("http://127.0.0.1:4723").toURL();

		// Initialize driver
		driver = new AndroidDriver(serverUrl, options);
		// Initialize wait
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_deny_button")).click();
		driver.findElement(AppiumBy.id("com.app.todolist:id/btn_skip")).click();
	}

	@Test(priority = 1)
	public void listToADDTask() {
		// click on the buttuon add new 'task
		driver.findElement(AppiumBy.id("com.app.todolist:id/fab_new_task")).click();
		// add 1st tasks
		driver.findElement(AppiumBy.id("com.app.todolist:id/et_new_task_name")).sendKeys("Activity 1");
		// click on priority
		driver.findElement(AppiumBy.id("com.app.todolist:id/tv_new_task_priority")).click();
		// select high
		driver.findElement(AppiumBy.xpath(
				"//android.widget.ListView[@resource-id=\"android:id/select_dialog_listview\"]/android.widget.LinearLayout[1]"))
				.click();
		// click okay
		driver.findElement(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")).click();

		// task2
		// click on the buttuon add new 'task
		driver.findElement(AppiumBy.id("com.app.todolist:id/fab_new_task")).click();
		// add 1st tasks
		driver.findElement(AppiumBy.id("com.app.todolist:id/et_new_task_name")).sendKeys("Activity 2");
		// click on priority
		driver.findElement(AppiumBy.id("com.app.todolist:id/tv_new_task_priority")).click();
		// select high
		driver.findElement(AppiumBy.xpath(
				"//android.widget.ListView[@resource-id=\"android:id/select_dialog_listview\"]/android.widget.LinearLayout[2]"))
				.click();
		// click okay
		driver.findElement(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")).click();

		// task3
		driver.findElement(AppiumBy.id("com.app.todolist:id/fab_new_task")).click();
		// add 1st tasks
		driver.findElement(AppiumBy.id("com.app.todolist:id/et_new_task_name")).sendKeys("Activity 3");
		// click on priority
		driver.findElement(AppiumBy.id("com.app.todolist:id/tv_new_task_priority")).click();
		// select high
		driver.findElement(
				AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Low\"]"))
				.click();
		// click okay
		driver.findElement(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")).click();

		// assert
		String act1 = driver.findElement(AppiumBy.xpath(
				"//android.widget.TextView[@resource-id=\"com.app.todolist:id/tv_exlv_task_name\" and @text=\"Activity 1\"]"))
				.getText();
		assertEquals(act1, "Activity 1");
		String act2 = driver.findElement(AppiumBy.xpath(
				"//android.widget.TextView[@resource-id=\"com.app.todolist:id/tv_exlv_task_name\" and @text=\"Activity 2\"]"))
				.getText();
		assertEquals(act2, "Activity 2");
		String act3 = driver.findElement(AppiumBy.xpath(
				"//android.widget.TextView[@resource-id=\"com.app.todolist:id/tv_exlv_task_name\" and @text=\"Activity 3\"]"))
				.getText();
		assertEquals(act3, "Activity 3");
	}

	@Test(priority = 2)
	public void editTaskAddDeatils() {

		Dimension dims = driver.manage().window().getSize();
		// calculate the start and end points
		Point start = new Point((int) (0.30 * dims.getWidth()), (int) (0.14 * dims.getHeight()));
		new ActionBase().doLongPress(driver, start);
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Edit To-Do Task\"]")))
				.click();
		driver.findElement(AppiumBy.id("com.app.todolist:id/tv_todo_list_deadline")).click();
		driver.findElement(AppiumBy.accessibilityId("25 April 2026")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.app.todolist:id/bt_deadline_ok")))
				.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")))
				.click();
		// driver.findElement(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")).click();
		// check deadline
		String deadline = wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("//android.widget.TextView[@text=\"Deadline: 25.04.2026\"]"))).getText();

		assertEquals(deadline, "Deadline: 25.04.2026");
	}

	@Test(priority = 3)
	public void markTasksCompleted() {
		// maker 2 tasks compeleted
		// click on check box
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				AppiumBy.xpath("(//android.widget.CheckBox[@resource-id=\"com.app.todolist:id/cb_task_done\"])[1]")))
				.click();
		driver.findElement(
				AppiumBy.xpath("(//android.widget.CheckBox[@resource-id=\"com.app.todolist:id/cb_task_done\"])[2]"))
				.click();
		// longpress on 3rd actvity

		Dimension dims = driver.manage().window().getSize();
		// calculate the start and end points
		Point start = new Point((int) (0.22 * dims.getWidth()), (int) (0.29 * dims.getHeight()));
		new ActionBase().doLongPress(driver, start);
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Edit To-Do Task\"]")))
				.click();

		// mark 3rd task 50%
		Point starts = new Point((int) (0.28 * dims.getWidth()), (int) (0.55 * dims.getHeight()));
		Point end = new Point((int) (0.60 * dims.getWidth()), (int) (0.55 * dims.getHeight()));

		// perform swipe

		new ActionBase().doSwipe(driver, 2000, starts, end);
		String percents = wait.until(
				ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.app.todolist:id/new_task_progress")))
				.getText();
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.app.todolist:id/bt_new_task_ok")))
				.click();
		System.out.println(percents);
		// assertEquals(perecn)

		// click on option go to complted task
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"More options\"]"))).click();
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.app.todolist:id/title\" and @text=\"Completed tasks\"]")))
				.click();

		// verify 2 tasks prestend
		String check1 = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Activity 1\"]"))
		.getText();
		String check2 = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Activity 2\"]"))
		.getText();

		assertEquals(check1,"Activity 1");
		assertEquals(check2,"Activity 2");
		

	}

	@AfterClass
	public void TearDown() {
		driver.quit();
	}
}
