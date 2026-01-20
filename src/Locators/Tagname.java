package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tagname {
	public static void main(String[] args)  throws InterruptedException {
		// open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//waiting condition
		Thread.sleep(3000);
		//enter into DWS page
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchField = driver.findElement(By.tagName("input"));
		searchField.sendKeys("idly vada");
		//close the browser
		Thread.sleep(5000);
		driver.close();
		
	}

}
