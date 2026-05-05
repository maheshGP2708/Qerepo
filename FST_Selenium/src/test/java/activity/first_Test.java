package activity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class first_Test {
	public static void main(String[] args) {
		// Initilaze web browser
		WebDriver driver = new FirefoxDriver();
		try {
			// open the page
			driver.get("https://training-support.net/");
			// verify the web page
			System.out.println(driver.getTitle());

			// close the active tab
		} finally {
			//driver.close();
			// close the browser
			driver.quit();
		}
	}
}
