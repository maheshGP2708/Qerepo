package stepDefinations;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Alerts5 extends baseClass {

		Alert alert;
		@Given("the Alert page verify the page")
		public void checkAlertpage() {
			//check the page title
			driver.get("https://training-support.net/webelements/alerts");
			
			assertEquals(driver.getTitle(),"Selenium: Alerts");
			
		}
		
		@When("the simple Alert is clicked")
		public void clickSimpleAlert() {
			driver.findElement(By.xpath("//button[text()='Simple']"));
			
			
		}
		
		@Then("Alert should me triggered")
		public void verifytheAlert() {
			alert = driver.switchTo().alert();
		}
		
		@Given("the Alert page verify the page")
		public void checkthetitle() {
			
		}
		
		@When("the confrimation Alert is clicked")
		public void ClickonConfrimAlert() {
			
		}
		
		@Then("Alert should me triggered")
		public void verifyTheAlert() {
			
		}
		
		
		

		@Given("the Alert page verify the page")
		public void checkthepage() {
			
		
		
		}
		
		@When("the prompt Alert is clicked")
		public void ClickonPrompt() {
			
		}
		@Then("Alert should me triggered" )
		public void Checktheprompt() {
			
		}
	}

