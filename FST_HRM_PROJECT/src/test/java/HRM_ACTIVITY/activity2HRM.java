package HRM_ACTIVITY;

import java.time.Duration;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class activity2HRM {

	
	WebDriver driver ;
	WebDriverWait wait ;
	
	//setup
	@BeforeClass
	public void setUp() {
		driver = new FirefoxDriver();
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://alchemy.hguy.co/orangehrm/");
	}

	//get the url of header image
	@Test
	public void getTheUrlHeader() {
	    WebElement logo = driver.findElement(By.xpath("//img[contains(@src,'logo.png')]"));

	    String src = logo.getAttribute("src");
	    assertEquals(src,"https://alchemy.hguy.co/orangehrm/symfony/web/webres_5d69118beeec64.10301452/themes/default/images/login/logo.png");

	}
		
		
	
	
	@AfterClass
	public void tearDown() {
		driver.close();
	}
		
		
		
	
	
}
