package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleDrag {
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
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[text()='Drag Multiple']")).click();
	    Thread.sleep(2000);
		WebElement multipleDrag = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		act.clickAndHold(multipleDrag).perform();
		Thread.sleep(2000); 
		WebElement multiple = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		act.clickAndHold(multiple).perform();
		
		WebElement dropArea = driver.findElement(By.id("dropZone1"));
		act.dragAndDrop(multipleDrag, dropArea).dragAndDrop(multiple, dropArea).perform();
		Thread.sleep(5000);
		driver.close();
	}
}
