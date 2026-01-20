package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskofFacebook {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("firstname")).sendKeys("Sanjiwani");
		Thread.sleep(1000);
		driver.findElement(By.name("lastname")).sendKeys("Jogdand");
		Thread.sleep(1000);
		driver.findElement(By.name("birthday_day")).sendKeys("14");
		Thread.sleep(1000);
		driver.findElement(By.name("birthday_month")).sendKeys("March");
		Thread.sleep(1000);
		driver.findElement(By.name("birthday_year")).sendKeys("2002");
		Thread.sleep(1000);
		driver.findElement(By.id("sex")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("reg_email__")).sendKeys("sanjavanijogdand@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.name("reg_passwd__")).sendKeys("Sani@1432");
		Thread.sleep(3000);
		driver.close();
		
		
		
;
		
	}

}
