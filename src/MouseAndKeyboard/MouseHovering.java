package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHovering {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://www.myntra.com/");
	Thread.sleep(2000);
	Actions act = new Actions(driver);
	WebElement genz = driver.findElement(By.xpath("//a[@data-group='genz']"));
	//act.moveToElement(genz).perform();
	WebElement sweetShirt = driver.findElement(By.xpath("//a[text()='Sweaters Under ₹899']"));
	//act.moveToElement(sweetShirt).perform();
	act.moveToElement(genz).click(sweetShirt).perform();
	Thread.sleep(3000);
	driver.close();
}
}
