package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement source = driver.findElement(By.id("node"));
        WebElement source_1 = driver.findElement(By.id("angular"));
        WebElement source_2 = driver.findElement(By.id("mongo"));
        WebElement target = driver.findElement(By.id("droparea"));
        act.dragAndDrop(source, target).dragAndDrop(source_1, target).dragAndDrop(source_2, target).perform();
       
        Thread.sleep(2000);
        driver.quit();
        
	}
}
