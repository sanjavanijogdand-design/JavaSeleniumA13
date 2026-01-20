package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsOfDemoAppQsp {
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
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		Thread.sleep(2000);
        WebElement source = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
        WebElement source2 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
	    WebElement target = driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/section/main/section/article/aside/div/aside/div/div/div/section[2]/div[1]"));
	    act.dragAndDrop(source, target).dragAndDrop(source2, target).perform();
	    
	    Thread.sleep(3000);
	    
	    WebElement source3 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
	    WebElement source4 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
	    WebElement target2 = driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/section/main/section/article/aside/div/aside/div/div/div/section[2]/div[2]"));
	    act.dragAndDrop(source3, target2).dragAndDrop(source4, target2).perform();
	    Thread.sleep(2000);
		Thread.sleep(3000);
		driver.close();
		
	}

}
