package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskofRelativeXpath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='radio'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='radio'])[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='58'])")).click();
		Thread.sleep(1000);
		//driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
		//Thread.sleep(1000);
		//driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		//Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='1'])")).clear();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='1'])")).sendKeys("2");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Add to cart'])")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Shopping cart')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(@id,'checkout')]")).click();
		Thread.sleep(1000);
		driver.close();
		
		
		
		
		
		
		
		
		
	}

}
