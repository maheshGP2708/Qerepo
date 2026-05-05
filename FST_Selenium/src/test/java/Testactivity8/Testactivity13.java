package Testactivity8;

//No. of columns:
//List<WebElement> cols = driver.findElements(By.xpath("//table[@id='customers']/thead/tr/th"));
//OR
//List<WebElement> cols = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[1]/td"));
//cols.size();
//
//No. of rows:
//List<WebElement> rows = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
//rows.size();
//
//Print the title of Book 3:
//String cell3Title = driver.findElement(By.xpath("//table/tbody/tr[3]/td[1]")).getText();
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Testactivity13 {
	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		try {
			driver.get("https://training-support.net/webelements/tables");
			System.out.println(driver.getTitle());
			// get all rws , col
			List<WebElement> cols = driver.findElements(By.xpath("//table/thead/tr/th"));
			List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
			System.out.println(cols.size());
			System.out.println(rows.size());
			// 3 row data
			String row3 = driver.findElement(By.xpath("//table/tbody/tr[3]/td")).getText();
			// find and print al the values
			String col2Row2 = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]")).getText();
			System.out.println(row3);
			System.out.println(col2Row2);

		} finally {
			driver.close();

		}
	}

}
