package stepDefinations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class LoginSteps extends baseClass{

	
	@Given("the user is on login page")
	public void openpage() {
		driver.get("https://training-support.net/webelements/login-form/");
		//verify the title by assert
		assertEquals(driver.getTitle(),"Selenium: Login Form");
	}
	
	@When("they enter the vaild cerdentails")
	public void checkTheCerd() {
		//creat a object to pass the user n password name 
	WebElement username = driver.findElement(By.id("username"));
	WebElement password = driver.findElement(By.id("password"));
	//now send value into the object 
	username.sendKeys("admin");
	password.sendKeys("password");
	//click the submit button
	driver.findElement(By.xpath("//button[(text()='Submit')]")).click();
	
	
	
	}
	
	@Then("they will redirected to the successful page")
	public void verfiyloginSuccessful() {
		
		String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.text-gray-800"))).getText();
		assertEquals(message,"Welcome Back, Admin!");
	}
	
	@Given("the user is on the login page")
	public void verifythepage() {
		driver.get("https://training-support.net/webelements/login-form/");
		//verify the title by assert
		assertEquals(driver.getTitle(),"Selenium: Login Form");
	}
	
	@When("they enter {string} and {string}")
	public void checkTheuser() {
		//creat a object to pass the user n password name 
	WebElement username = driver.findElement(By.id("username"));
	WebElement password = driver.findElement(By.id("password"));
	//now send value into the object 
	username.sendKeys("admin");
	password.sendKeys("password");
	}
	
	@And("click the submit button")
	public void clickTheButton() {
		//click the submit button
		driver.findElement(By.xpath("//button[(text()='Submit')]")).click();
		
	}
	
	@Then("the message displays {string}")
	public void theDisplay() {
		
		String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.text-gray-800"))).getText();
		assertEquals(message,"Welcome Back, Admin!");
		
	
}
	
	
	
	
	
	
	
	
	
	
	
	
}
