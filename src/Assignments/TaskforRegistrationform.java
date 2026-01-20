package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskforRegistrationform {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(1000);
	    driver.findElement(By.id("FirstName")).sendKeys("Sanjiwani");
	    Thread.sleep(1000);
	    driver.findElement(By.id("LastName")).sendKeys("Jogdand");
	    Thread.sleep(1000);
	    driver.findElement(By.id("Email")).sendKeys("sanjavanijogdand@gmail.com");
	    Thread.sleep(1000);
	    driver.findElement(By.id("Password")).sendKeys("Sani@1234");
	    Thread.sleep(1000);
	    driver.findElement(By.id("ConfirmPassword")).sendKeys("Sani@1234");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input[value='Register']")).click();
	    Thread.sleep(1000);
	    driver.close();
	    
	    
		
	}

}
