package HRM_ACTIVITY;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class activity5HRM {
	
	
	WebDriver driver;
	WebDriverWait wait;
	@BeforeClass
	public void setup() {
	driver = new FirefoxDriver();
	wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	driver.get("https://alchemy.hguy.co/orangehrm/symfony/web/index.php/auth/login");
	}
	
	@Test(priority =1)
	public void checkValidCredentils() {

	// Clear previous inputs
	driver.findElement(By.id("txtUsername")).clear();
	driver.findElement(By.id("txtPassword")).clear();

	// Enter correct credentials
	driver.findElement(By.id("txtUsername")).sendKeys("orange");
	driver.findElement(By.id("txtPassword")).sendKeys("orangepassword123");
	driver.findElement(By.id("btnLogin")).click();

	String RedirectedPage = driver.findElement(By.id("menu_dashboard_index")).getText();
	assertEquals(RedirectedPage, "Dashboard");
	}
	@Test(priority=2)
	//click on myinfo button
	public void clickOnMyinfo() {
		driver.findElement(By.id("menu_pim_viewMyDetails")).click();
		
	}
	
	@Parameters("gender")
	@Test(priority=3)
	public void fillAllDetails(String gender) {

	    // Click Edit
	    WebElement editBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(By.id("btnSave"))
	    );
	    editBtn.click();

	    // Wait until enabled
	    WebElement firstName = driver.findElement(By.id("personal_txtEmpFirstName"));
	    wait.until(driver -> firstName.isEnabled());

	    firstName.clear();
	    firstName.sendKeys("Mahesh");

	    WebElement lastName = driver.findElement(By.id("personal_txtEmpLastName"));
	    lastName.clear();
	    lastName.sendKeys("Gajula");

	    // Gender
	    String value = gender.equalsIgnoreCase("male") ? "1" : "2";
	    driver.findElement(By.xpath("//input[@name='personal[optGender]' and @value='" + value + "']")).click();

	    // Nationality
	    Select nationality = new Select(driver.findElement(By.id("personal_cmbNation")));
	    nationality.selectByVisibleText("Indian");

	    // DOB
	    WebElement dob = driver.findElement(By.id("personal_DOB"));
	    dob.clear();
	    dob.sendKeys("2004-04-04");

	    // Save
	    driver.findElement(By.id("btnSave")).click();
	}
		
		

	
	@AfterClass
	public void teardown() {
	driver.close();
	}
	

}

