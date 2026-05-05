package Testactivity8;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Testactivity18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		try {
			driver.get("https://training-support.net/webelements/alerts");
			System.out.println(driver.getTitle());

//			new Testactivity18().handleConformationAlert(driver);
//			new Testactivity18().handleConformationAlert(driver);
			new Testactivity18().handlePromptAlert(driver);
		}finally {
			driver.close();
		}
		
	}
//	public void handleSimpleAlert(WebDriver driver) {
//		
//		//Click the button to trigger an alert 
//		driver.findElement(By.id("simple")).click();
//		//swtich focus to the alert
//		Alert simpleAlert = driver.switchTo().alert();
//		//print the alert message 
//		System.out.println(simpleAlert.getText());
//		//click the ok
//		simpleAlert.accept();
//		
//		
//	}
	
//	public void handleConformationAlert(WebDriver driver) {
//		//click on the conformation Alert
//		driver.findElement(By.id("confirmation")).click();
//		//swtich the fovus on the alter 
//		Alert confimAlert = driver.switchTo().alert();
//		//print alret message 
//		System.out.println(confimAlert.getText());
//		//click no
//		confimAlert.dismiss();
//		
//	}
	public void handlePromptAlert(WebDriver driver) {
		// Click the button to trigger an alert
		driver.findElement(By.id("prompt")).click();
		// Switch focus to the alert
		Alert promptAlert = driver.switchTo().alert();
		// Print the alert message
		System.out.println(promptAlert.getText());
		// Type in the alert
		promptAlert.sendKeys("Hello");
		// Click OK on the alert
		promptAlert.accept();

		// Print message
		System.out.println(driver.findElement(By.id("result")).getText());
	}
}