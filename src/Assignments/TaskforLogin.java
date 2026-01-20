package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskforLogin {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	Thread.sleep(2000);
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	driver.findElement(By.className("ico-login")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("Email")).sendKeys("sanjivanijogdand188@gmail.com");
	Thread.sleep(1000);
	driver.findElement(By.id("Password")).sendKeys("Sani@1432");
	Thread.sleep(1000);
	driver.findElement(By.id("RememberMe")).click();
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[value='Log in']")).click();
    //driver.findElement(By.className("forgot-password")).click();
    Thread.sleep(3000);
    driver.close();
    
    
	
	
	
	
	
}
}
