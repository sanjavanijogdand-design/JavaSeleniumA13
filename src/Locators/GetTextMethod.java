package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextMethod {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//WebElement register = driver.findElement(By.className("ico-register"));
		WebElement register = driver.findElement(By.linkText("Register"));
		System.out.println("text in targeted webElement is :" +register.getText());
		Thread.sleep(5000);
		driver.close();
		
		
	}

}
