package ClassTask;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleBrowserInDemoWebShopTask {
	public static void main(String[] args) throws InterruptedException {
		String expected_url= "https://x.com/nopCommerce";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		List<WebElement> link = driver.findElements(By.xpath("//a[contains(@target,'_blank')]"));
		 for(WebElement web : link) {
		    	act.keyDown(Keys.CONTROL).click(web).perform();
		    	Thread.sleep(1000);	
		    }
		Thread.sleep(1000);
		 Set<String> childs = driver.getWindowHandles();
		    System.out.println(childs);
		    for(String str : childs) {
		    	driver.switchTo().window(str);
		    	Thread.sleep(2000);
		    	String actual_url = driver.getCurrentUrl();
		    	
		    	if (expected_url.equals(actual_url)) {
		    		driver.findElement(By.xpath("//span[text()='Create account']")).click();
		    		Thread.sleep(2000);
		    	}
		    }
		    Thread.sleep(2000);
		    driver.quit();
	}
}
