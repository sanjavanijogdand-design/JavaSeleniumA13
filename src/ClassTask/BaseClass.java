package ClassTask;

import java.util.Random;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClass {
	public static ChromeDriver driver = null;
	public static void preCondition() throws InterruptedException {
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void register() throws InterruptedException {
		Actions act = new Actions(driver);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(1000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(1000);
		act.keyDown(Keys.ENTER).perform();
		Thread.sleep(1000);
		
		 Random random = new Random();
	        int num = random.nextInt(99999);
	        String randomEmail = "sanjiwanijogdand" + num + "@gmail.com";
        
		 for (int i = 0; i < 26; i++) {  
			
			 act.keyDown(Keys.TAB).perform();
				        
	            Thread.sleep(300);
		 }     
		        act.keyDown(Keys.RIGHT).perform();
	            act.sendKeys("Sanjiwani").perform();
	            Thread.sleep(1000);
	            act.keyDown(Keys.TAB).perform();
		        act.sendKeys("Jogdand").perform();
		        Thread.sleep(1000);
		        act.keyDown(Keys.TAB).perform();
		        act.sendKeys(randomEmail).perform();
		        Thread.sleep(1000);
		        act.keyDown(Keys.TAB).perform();
		        act.sendKeys("Sani@1432").perform();
		        Thread.sleep(1000);
		        act.keyDown(Keys.TAB).perform();
		        act.sendKeys("Sani@1432").perform();
		        Thread.sleep(1000);
		        act.keyDown(Keys.TAB).perform();
		        act.keyDown(Keys.ENTER).perform();
		        Thread.sleep(2000);
		        driver.quit();	
				
	}
	
}
