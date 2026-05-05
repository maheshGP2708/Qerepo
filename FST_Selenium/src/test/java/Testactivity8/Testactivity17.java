package Testactivity8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Testactivity17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		try {
			driver.get("https://training-support.net/webelements/selects");
			System.out.println(driver.getTitle());
			
			//locate the select element and ccreat the slect object 
			WebElement selectElem = driver.findElement(By.cssSelector("select.h-80"));
			Select mulitlist = new Select(selectElem);
			
			//select the "html"
			mulitlist.selectByVisibleText("HTML");
			//select 4,5,6, by using the index options 
			mulitlist.selectByIndex(3);
			mulitlist.selectByIndex(4);
			mulitlist.selectByIndex(5);
			//select the "node" option using the value
			mulitlist.selectByValue("nodejs");
			
			//to check slected options
			for(WebElement options:mulitlist.getAllSelectedOptions()) {
				System.out.println(options.getText());
				
			}
			
			mulitlist.deselectByIndex(4);
			//to check after the deslecting 
			for(WebElement options:mulitlist.getAllSelectedOptions()) {
				System.out.println(options.getText());
			}

		} finally {
			driver.close();

		}

	}

}
