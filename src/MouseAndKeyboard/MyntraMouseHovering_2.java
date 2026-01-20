package MouseAndKeyboard;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MyntraMouseHovering_2 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		List<WebElement> actions = driver.findElements(By.xpath("//a[@class='desktop-main']"));
		for(WebElement web : actions) {
			act.moveToElement(web).perform();
			Thread.sleep(2000);
		}
		Thread.sleep(3000);
		driver.quit();
		
	}

}
