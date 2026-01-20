package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskofAbsoluteXpath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[2]/div[2]/div//div[2]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[2]/div[2]/div[2]/input")).sendKeys("Sanjiwani");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[2]/div[2]/div[3]/input")).sendKeys("Jogdand");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[2]/div[2]/div[4]/input")).sendKeys("sanjavanijogdand@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[3]/div[2]/div[1]/input")).sendKeys("Sani@1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[3]/div[2]/div[2]/input")).sendKeys("Sani@1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]//form/div/div[2]/div[4]/input")).click();
		Thread.sleep(1000);
		driver.close();
		
	}

}
