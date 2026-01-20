package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskofGiftCart {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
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
	    driver.findElement(By.name("removefromcart")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.name("updatecart")).click();
	    Thread.sleep(2000);
	    driver.close();
		
	}

}
