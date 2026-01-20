package Assignments;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ChildBrowserPopUp {
	public static void main(String[] args) throws InterruptedException {
		String facebook = "https://www.facebook.com/nopCommerce";
		String twitter = "https://x.com/nopCommerce";
		String googlePluse ="";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		//WebElement followUs = driver.findElement(By.xpath("//h3[text()='Follow us']"));
		//act.scrollToElement(followUs).perform();
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		List<WebElement> link = driver.findElements(By.xpath("//div[@class='column follow us']"));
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
			    	
			    	if (facebook.equals(actual_url)) {
			    		driver.findElement(By.xpath("//span[text()='Email address or phone number']")).sendKeys("sanjawanijogdand@gmail.com");
			    		Thread.sleep(2000);
			    		driver.findElement(By.xpath("//input[contains(@type,'password')]")).sendKeys("Sani@1234");
			    		Thread.sleep(2000);
			    	}
			    	else if(twitter.equals(actual_url)) {
			    		
			    		
			    	}
			    	
		
			    }
			    Thread.sleep(2000);
			    driver.quit();
}
}
