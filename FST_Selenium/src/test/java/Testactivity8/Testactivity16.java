package Testactivity8;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Testactivity16 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		try {
			driver.get("https://training-support.net/webelements/selects");
			System.out.println(driver.getTitle());
			
			//locate the select element and ccreat the slect object 
			WebElement selectElem = driver.findElement(By.cssSelector("select.h-10"));
			Select dropdown = new Select(selectElem);
			
			//select the second option using the visible text
			dropdown.selectByVisibleText("One");
			System.out.println(dropdown.getFirstSelectedOption().getText());
			//select the third opiton using the index 
			dropdown.selectByIndex(2);
			System.out.println(dropdown.getFirstSelectedOption().getText());
			//select by the value 
			dropdown.selectByValue("three");
			System.out.println(dropdown.getFirstSelectedOption().getText());

		} finally {
			driver.close();

		}

	}
}
