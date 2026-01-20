package ScreenShot;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonWinterClothsScreenshot {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//form[contains(@method,'get')]")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Winter cloths");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		 List<WebElement> products = driver.findElements(By.xpath("//div[@role='listitem']"));

         // Print product names
         System.out.println("Winter Clothes Products:");
         System.out.println("------------------------");

         for (WebElement product : products) {
             System.out.println(product.getText());
         }
	
	}
}

