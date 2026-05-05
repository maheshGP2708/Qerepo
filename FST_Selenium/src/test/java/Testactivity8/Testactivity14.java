package Testactivity8;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Testactivity14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		try {
			driver.get("https://training-support.net/webelements/tables");
			System.out.println(driver.getTitle());
			// get all rws , col
			List<WebElement> cols = driver.findElements(By.xpath("//table/thead/tr/th"));
			List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
			System.out.println(cols.size());
			System.out.println(rows.size());
			// 5th row name of the book data
			String row5 = driver.findElement(By.xpath("//table/tbody/tr[5]/td[2]")).getText();
			System.out.println(row5);
			// find and print al the values for ascending click again for decending 
			driver.findElement(By.xpath("//table/thead/tr/th[5]")).click();
			//find and print the bookname in 5th row again
			String afterSORT = driver.findElement(By.xpath("//table/tbody/tr[5]/td[2]")).getText();
			System.out.println(afterSORT);

		} finally {
			driver.close();

		}

	}

}
