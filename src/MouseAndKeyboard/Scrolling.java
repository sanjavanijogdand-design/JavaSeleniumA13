package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
	//	not usable for other devices
    //    act.scrollByAmount(0, 500).perform();		
		WebElement selenium = driver.findElement(By.id("node"));
		act.scrollToElement(selenium).perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
