package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoveringTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Mouse Hover']")).click();
		Thread.sleep(6000);
		
		WebElement icon = driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/section/main/section/article/aside/div/aside/div/div/form/div[1]/img[2]"));
	    act.moveToElement(icon).perform();
	    Thread.sleep(5000);
	    WebElement icon1 = driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/section/main/section/article/aside/div/aside/div/div/form/div[1]/img[2]"));
	   act.moveToElement(icon1).perform();
	   
	   driver.findElement(By.xpath("//a[text()='Ratings']")).click();
	   Thread.sleep(6000);
	   
	   List<WebElement> ratings = driver.findElements(By.xpath("//input[@name='radio']"));
	   for(WebElement web : ratings) {
		   act.moveToElement(web).perform();
		   Thread.sleep(2000);
	   }
	    Thread.sleep(3000);
	    driver.close();
	
	}
	

}
