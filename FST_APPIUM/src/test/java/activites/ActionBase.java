package activites;

import static java.time.Duration.ofMillis;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumDriver;

public class ActionBase {
	// Set the point type
	private final PointerInput finger = new PointerInput(Kind.TOUCH, "finger");

	// Create the swipe gesture
	public void doSwipe(AppiumDriver driver, int duration, Point starts, Point end) {
		// Create the sequence of actions
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(ofMillis(0), viewport(), starts.getX(), starts.getY()));
		swipe.addAction(finger.createPointerDown(MouseButton.LEFT.asArg())); // 0 = Left click
		swipe.addAction(finger.createPointerMove(ofMillis(duration), viewport(), end.getX(), end.getY()));
		swipe.addAction(finger.createPointerUp(MouseButton.LEFT.asArg())); // 0 = Left click

		// Perform the swipe
		driver.perform(Arrays.asList(swipe));
	}

	// Create the tap gesture
	public void doTap(AppiumDriver driver, Point start) {
		// Create the sequence of actions
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(ofMillis(0), viewport(), start.getX(), start.getY()));
		tap.addAction(finger.createPointerDown(0)); // 0 = Left click
		tap.addAction(finger.createPointerUp(0)); // 0 = Left click

		// Perform the swipe
		driver.perform(Arrays.asList(tap));
	}

	// Create the longpress gesture
	public void doLongPress(AppiumDriver driver, Point start) {
		// Create the sequence of actions
		Sequence longPress = new Sequence(finger, 1);
		longPress.addAction(finger.createPointerMove(ofMillis(0), viewport(), start.getX(), start.getY()));
		longPress.addAction(finger.createPointerDown(0)); // 0 = Left click
		longPress.addAction(new Pause(finger, Duration.ofMillis(1000)));
		longPress.addAction(finger.createPointerUp(0)); // 0 = Left click
		// Perform the swipe
		driver.perform(Arrays.asList(longPress));
	}
}
	
//	public void scrollDown(AppiumDriver driver, Point starts, Point end) {
//
//	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
//
//	    Sequence scroll = new Sequence(finger, 1);
//
//	    scroll.addAction(finger.createPointerMove(
//	            Duration.ofMillis(0),
//	            PointerInput.Origin.viewport(),
//	            starts.getX(),
//	            starts.getY()
//	    ));
//
//	    scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//
//	    scroll.addAction(finger.createPointerMove(
//	            Duration.ofMillis(600),
//	            PointerInput.Origin.viewport(),
//	            end.getX(),
//	            end.getY()
//	    ));
//
//	    scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//	    driver.perform(Arrays.asList(scroll));
//	}
//}


//
//To use the action functions:
//1. Find the phone dimensions: getSize() -> Dimension
//    - width: 1080
//    - height: 2400
//2. Convert the percentage values to coordinates:
//    - For x: x% * width = .5 * 1080 = 540
//    - For y: y% * height = .85 * 2400 = 2040
//3. Add x and y to Point, with typecast:
//    - Point start = new Point((int) x, (int) y)
//    - Point end = new Point((int) x, (int) y)
//4. Pass Points to actions functions as arguments
//    - doSwipe(driver, 200, start, end)