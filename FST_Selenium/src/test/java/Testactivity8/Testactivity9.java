package Testactivity8;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Testactivity9 {
	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		Actions bulider = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		try {
			driver.get("https://training-support.net/webelements/drag-drop/");
			//print title
			System.out.println(driver.getTitle());
			
		WebElement moveball = driver.findElement(By.id("ball"));
		WebElement dropzone1 = driver.findElement(By.id("dropzone1"));
		WebElement dropzone2 = driver.findElement(By.id("dropzone2"));
		
		//simulate the click and drag n drop on dropzone1 
		bulider.clickAndHold(moveball).dragAndDrop(moveball, dropzone1).perform();
		//verfiy the ball is in dropzone1
		System.out.println(driver.findElement(By.xpath("//span[text()='Dropped!']")).getText());
		//move to dropzone2
		bulider.clickAndHold(moveball).dragAndDrop(dropzone1, dropzone2).build().perform();
		//verify the ball in dropzone2
		System.out.println(driver.findElement(By.xpath("//span[text()='Dropped!']")).getText());
		
		
		
		} finally{
			driver.close();
			
		}
	}

}
