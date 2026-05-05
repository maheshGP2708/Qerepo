package examples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class exampletest1 {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(05));
		try {
		driver.get("https://training-support.net/");
		System.out.println(driver.getTitle());
//		String m=driver.getCurrentUrl();
//		System.out.println(m);
		
		//driver.findElement(By.xpath("//a[contains(@class,'svelte-4bhb3l']")).click();
//		driver.findElement(By.xpath("//a[text()='About Us']")).click();
		
		driver.findElement(By.xpath("//a[contains(text(),'About Us')]")).click();
		System.out.println(driver.getTitle());
		}
		
		finally {
			driver.quit();
		}
		
	}

}
