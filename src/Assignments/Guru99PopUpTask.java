package Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru99PopUpTask {
	public static void main(String[] args) throws InterruptedException {
	    ChromeDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    Thread.sleep(2000);
	    driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	    Thread.sleep(2000);
	    Actions act = new Actions(driver);
	    WebElement rightClickMe = driver.findElement(By.xpath("//span[text()='right click me']"));
	    Thread.sleep(1000);
	    WebElement edit = driver.findElement(By.xpath("//span[text()='Edit']"));
		act.contextClick(rightClickMe).click(edit).perform();
		Thread.sleep(1000);
		Alert alt = driver.switchTo().alert();
	    alt.accept();
	    Thread.sleep(2000);
		
		WebElement cut = driver.findElement(By.xpath("//span[text()='Cut']"));
		act.contextClick(rightClickMe).click(cut).perform();
		Thread.sleep(1000);
	    alt.accept();
		Thread.sleep(2000);
		
		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
		act.contextClick(rightClickMe).click(copy).perform();
		Thread.sleep(1000);
	    alt.accept();
		Thread.sleep(2000);
		
		WebElement paste = driver.findElement(By.xpath("//span[text()='Paste']"));
		act.contextClick(rightClickMe).click(paste).perform();
		Thread.sleep(1000);
	    alt.accept();
		Thread.sleep(2000);
		
		WebElement delete = driver.findElement(By.xpath("//span[text()='Delete']"));
		act.contextClick(rightClickMe).click(delete).perform();
		Thread.sleep(1000);
	    alt.accept();
		Thread.sleep(2000);
		
		WebElement quit = driver.findElement(By.xpath("//span[text()='Quit']"));
		act.contextClick(rightClickMe).click(quit).perform();
		Thread.sleep(1000);
	    alt.accept();
		Thread.sleep(2000);
		driver.close();
	    
	}

}
