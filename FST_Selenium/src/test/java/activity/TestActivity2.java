package activity;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestActivity2 {
	public static void main(String[] args) {
		// Initilaze web browser
		WebDriver driver = new FirefoxDriver();
		//implicite time 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		try {
			// open the page
			driver.get("https://training-support.net/webelements/login-form/");
			// verify the web pagenew
			System.out.println(driver.getTitle());
			//locate the user and fill the user name 
			driver.findElement(By.id("username")).sendKeys("admin");
			
			//locate the password and fil it
			driver.findElement(By.id("password")).sendKeys("password");
			
			//locate and click the submit
			driver.findElement(By.cssSelector("button.svelte-1pdjkmx")).click();
			
			//get the text of logic successful 
			String message = driver.findElement(By.cssSelector(" h2.text-gray-800")).getAccessibleName();
			System.out.println(message);

			// close the active tab
		} finally {
			//driver.close();
			// close the browser
			driver.quit();
		}
	}
}
