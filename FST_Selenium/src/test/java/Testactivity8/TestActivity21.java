package Testactivity8;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestActivity21 {
	public static void main(String[] args) {
		// Initialize the driver object
		WebDriver driver = new FirefoxDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			// Open the page
			driver.get("https://training-support.net/webelements/tabs");
			// Verify the page title
			System.out.println(driver.getTitle());

			// Click on the button that opens a new page in another tab
			driver.findElement(By.xpath("//button[text()='Open A New Tab']")).click();
			
			
			
			
			for (String handle : driver.getWindowHandles()) {
				driver.switchTo().window(handle);
			}
			
			
			
			

			// Check for the word release
			while (true) {
			String word = wait
						.until(ExpectedConditions
								.visibilityOfElementLocated(By.xpath("//h2[contains(@class, 'text-gray-800')]/span")))
						.getText();
				System.out.println(word);
				if (word.equalsIgnoreCase("release")) {
					// If found, break
					System.out.println("Sweet" + word + "!!");
					break;
				} else {
					// If not found, open a new tab
					driver.findElement(By.xpath("//button[text()='Open Another One']")).click();
					// Switch to the new tab
					for (String handle : driver.getWindowHandles()) {
						driver.switchTo().window(handle);
					}
				}
			}
			
		} finally {
			// Close the browser
			driver.quit();
		}
	}
}