package Testactivity8;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//Using Selenium:
//
//Open a new browser to https://training-support.net/webelements/dynamic-content
//Get the title of the page and print it to the console.
//On the page, perform:
//Find and click the "Click me!" button.
//Wait till the word "release" appears.
//Get the text and print it to console.
//Close the browser.
public class Testactiivty10 {
	public static void main(String[] args)
	{
		WebDriver driver = new FirefoxDriver();
		//creat a action class pass the para as driver to actions on tht class
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		try {
			driver.get("https://training-support.net/webelements/dynamic-content");
			//get titel
			System.out.println(driver.getTitle());
			//perform click on the click me button
			driver.findElement(By.id("genButton")).click();
			//wait unti the relese word u get
			 wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("word"),"release"));
	
			 //get the etxt n print the 
			 System.out.println(driver.findElement(By.id("word")).getText());
		}finally {
			driver.close();
			
		}
	}

}
