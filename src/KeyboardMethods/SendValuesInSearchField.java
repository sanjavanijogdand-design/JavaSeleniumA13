package KeyboardMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValuesInSearchField {
	public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			Actions act = new Actions(driver);
			WebElement searchField = driver.findElement(By.id("small-searchterms"));
			act.sendKeys(searchField, "Mobile").perform();
			Thread.sleep(2000);
			driver.close();
	}

}
