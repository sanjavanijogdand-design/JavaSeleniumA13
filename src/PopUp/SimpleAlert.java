package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import UtilityClass.BaseClass;

public class SimpleAlert  extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(2000);
		
	//  do not use this because it can not handle it will avoid the warning
	//	Actions act = new Actions(driver);
	//	act.keyDown(Keys.ENTER).perform();
		Alert alt = driver.switchTo().alert();
		//System.out.println(driver.getText);
		alt.accept();                            // use for pressing OK
		Thread.sleep(2000);
		driver.close();
		
	}

}
