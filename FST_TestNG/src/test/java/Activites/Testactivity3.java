package Activites;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testactivity3 {
	
		
		WebDriver driver;
		WebDriverWait wait;
		

		@BeforeClass(alwaysRun=true)
		public void setUp() {
			// Initialize the objects
			driver = new FirefoxDriver();
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Open the page
			driver.get("https://training-support.net/webelements/target-practice");
		
		}
		
		@Test
		public void verifyPageTitle() {
			// Assert page title
			assertEquals(driver.getTitle(), "Selenium: Target Practice");
		}
		
		@Test(dependsOnMethods = {"verifyPageTitle"},groups= {"Headers"})
		public void headerTest1() {
			String Head3 = driver.findElement(By.cssSelector("h3.text-orange-600")).getText();
			
			assertEquals(Head3,"Heading #3");
		}
		
		@Test(dependsOnMethods = {"verifyPageTitle"},groups= {"Headers"})
		public void headerTest2() {
			
			String head5 = driver.findElement(By.cssSelector("h5.text-purple-600")).getCssValue("color");
			assertEquals(Color.fromString(head5).asHex(),"#9333ea");
			
		}
		
		@Test(dependsOnMethods = {"verifyPageTitle"},groups= {"buttons"})
		public void buttonTest3() {
			String Button1=driver.findElement(By.xpath("//button[text()='Emerald']")).getText();
			assertEquals(Button1,"Emerald");
	
		}
		@Test(dependsOnMethods = {"verifyPageTitle"},groups= {"buttons"})
		public void buttonTest4() {
			String Button2=driver.findElement(By.xpath("//button[text()='Purple']")).getText();
			String Button3=driver.findElement(By.xpath("//button[text()='Purple']")).getCssValue("color");
			
			assertEquals(Button2,"Purple");
			assertEquals(Color.fromString(Button3).asHex(),"#581c87");
			
		}

		
		@AfterClass(alwaysRun=true)
		public void tearDown() {
			// Close the browser
			driver.quit();
		}
	
}
