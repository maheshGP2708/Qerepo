package examples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class firefox {
 public static void main(String[] args) {
	 
	 WebDriver driver = new FirefoxDriver();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	 try {
	 driver.get("https://www.youtube.com/");
	 driver.getTitle();
	 
	 driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("selenium");
	 
	 driver.findElement(By.xpath("//span[@class='yt-icon-shape ytSpecIconShapeHost']")).click();
	 
//	 wait.until(ExpectedConditions.);
	 
//	 driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("admin");
	 } finally {
		 driver.close();
	 }
 }
}
