package stepDefinations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FirstTest extends baseClass {

	@Given("the user is on TS homepage")
	public void openPage() {
		// open the page
		driver.get("https://training-support.net/");
		// verfiy the page title

		assertEquals(driver.getTitle(), "Training Support");

	}

	@When("the user click the About us link")
	public void clickAbout() {
		// click the about us link
		driver.findElement(By.linkText("About Us")).click();

	}

	@Then("the user is redirected to the About page")
	public void verifyRedirect() {
		//verfiy this page by title 
		wait.until(ExpectedConditions.urlContains("about"));
		assertEquals(driver.getTitle(),"About Training Support");
	}

}
