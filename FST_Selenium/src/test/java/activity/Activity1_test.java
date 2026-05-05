package activity;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Activity1_test {
	public static void main(String[] args) {
		// Initilaze web browser
		WebDriver driver = new FirefoxDriver();
		try {
			// open the page
			driver.get("https://training-support.net/");
			// verify the web page
			System.out.println(driver.getTitle());
			
			//locate and click the about us 
			driver.findElement(By.className("svelte-4bhb3l")).click();
			driver.findElement(By.cssSelector("a.svelte-4bhb3l")).click();
			driver.findElement(By.linkText("About Us")).click(); 
			

			// close the active tab
		} finally {
			//driver.close();
			// close the browser
			driver.quit();
		}
	}
}
