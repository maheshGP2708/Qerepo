package Testactivity8;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class testactivity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		//action performs all chain actions at a time by creating the [] arraybof actions excuates alll at once 
		Actions bulider = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			
		
			driver.get("https://training-support.net/webelements/mouse-events/");
			System.out.println(driver.getTitle());
			List<WebElement> buttons = driver.findElements(By.cssSelector("h1.svelte-hs12g9"));
			WebElement cargoLock= buttons.get(0);
			WebElement cargoTom1=buttons.get(1);
			WebElement srcButton=buttons.get(2);
			WebElement Targetbutton=buttons.get(3);
			//left click
			//move cursor
			bulider.click(cargoLock).pause(2000)
			.moveToElement(cargoTom1).click().pause(2000)
			.build().perform();
			//print 
			String message = driver.findElement(By.id("result")).getText();
			System.out.println(message);
			
			//double the click
			bulider.doubleClick(srcButton).pause(2000)
			.contextClick(Targetbutton).perform();
			bulider.click(driver.findElement(By.xpath("//span[text()='Open']"))).pause(2000).build().perform();
//			
//			WebElement cargoLock = driver.findElement(By.xpath("//h1[@contains(text()='cargoLock')]"));
		} finally {
			driver.close();
		}
	}

}
