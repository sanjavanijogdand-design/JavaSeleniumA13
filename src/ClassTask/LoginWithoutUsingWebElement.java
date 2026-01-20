package ClassTask;

import java.util.Random;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

public class LoginWithoutUsingWebElement extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		register();
		Actions act = new Actions(driver);
		//act.keyDown(Keys.TAB).perform();
		//Thread.sleep(1000);
		//act.keyDown(Keys.TAB).perform();
		//Thread.sleep(1000);
		//act.keyDown(Keys.TAB).perform();
		//Thread.sleep(1000);
		//act.keyDown(Keys.ENTER).perform();
		//Thread.sleep(1000);
		
		// Random random = new Random();
	      //  int num = random.nextInt(99999);
	        //String randomEmail = "autoUser" + num + "@email.com";
		
		//for (int i = 0; i<22; i++) {  
			
			// act.keyDown(Keys.TAB).perform();
				         // TAB key
	          //  Thread.sleep(300);
		
		//}
		//act.keyDown(Keys.RIGHT).perform();
		act.sendKeys().perform();
        Thread.sleep(1000);
        act.keyDown(Keys.TAB).perform();
        act.sendKeys("Sani@1432").perform();
        Thread.sleep(1000);
        act.keyDown(Keys.TAB).perform();
        Thread.sleep(1000);
        act.keyDown(Keys.TAB).perform();
        Thread.sleep(1000);
        act.keyDown(Keys.TAB).perform();
        act.keyDown(Keys.ENTER).perform();
	}

}
