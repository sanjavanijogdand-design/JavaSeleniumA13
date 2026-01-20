package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollingUpAndDown {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.get("https://demo.automationtesting.in/Static.html");
	Thread.sleep(2000);
	Actions act = new Actions(driver);
	//WebElement footer = driver.findElement(By.xpath("//a[@title='Sakinalium Demo Site']"));
	//WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
	//act.scrollToElement(footer).perform();
	act.scrollByAmount(0, 1500).perform();
	
	Thread.sleep(3000);
	//act.scrollToElement(home).perform();
	//act.scrollByAmount(0, -1200).perform();
	Thread.sleep(4000);
	driver.quit();
	
	
	
}
}
