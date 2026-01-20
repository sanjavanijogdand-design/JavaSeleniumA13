package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru99 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		WebElement rightClickMe = driver.findElement(By.xpath("//span[text()='right click me']"));
		//act.moveToElement(rightClickMe).perform();
		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
		act.contextClick(rightClickMe).click(copy).perform();
		Thread.sleep(2000);
		driver.close();
	}

}

