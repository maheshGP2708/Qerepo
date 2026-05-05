package activity;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Testactivity3 {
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
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("admin");
			
			//locate the password and fil it
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("password");
			
			//locate and click the submit
			driver.findElement(By.xpath("//button[text()='Submit']")).click();
			
			//get the text of logic successful
			String message = driver.findElement(By.xpath("s//h2[contains(@class,'text-gray-800')")).getAccessibleName();
			System.out.println(message);

			// close the active tab
		} finally {
			//driver.close();
			// close the browser
			driver.quit();
		}
	}
}
