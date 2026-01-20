package UtilityClass;

import org.openqa.selenium.By;

public class Tc_003 extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		login();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='checkbox']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(3000);
		
		
		
		logout();
		postCondition();
	}

}
