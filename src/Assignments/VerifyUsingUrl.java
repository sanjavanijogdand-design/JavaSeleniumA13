package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyUsingUrl {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/" ;
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_url = driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) {
			System.out.println("I am in targeted webpage");
			driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			Thread.sleep(2000);
			driver.findElement(By.className("recipient-name")).sendKeys("Saurabh bande");
			Thread.sleep(1000);
			driver.findElement(By.className("recipient-email")).sendKeys("saurabhbande@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.className("sender-name")).sendKeys("Sanjiwani Jogdand");
			Thread.sleep(1000);
			driver.findElement(By.className("sender-email")).sendKeys("sanjavanijogdand@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.className("message")).sendKeys("Wish you many many happy returns of day dear!");
			Thread.sleep(1000);
			driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		    Thread.sleep(1000);
		    driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		    Thread.sleep(1000);
		    driver.findElement(By.id("add-to-cart-button-2")).click();
		    Thread.sleep(1000);
		    driver.findElement(By.linkText("Shopping cart")).click();
		    Thread.sleep(1000);
			System.out.println("TestCase is pass");
		}
		else {
			System.out.println("I am not in targeted webpage");
			driver.close();
			throw new Exception("TestCase is fail");
		}
		Thread.sleep(5000);
		driver.close();
	}

}
