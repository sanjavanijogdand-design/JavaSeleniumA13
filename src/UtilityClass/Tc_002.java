package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Tc_002 extends BaseClass {
	public static void main(String[] args) throws Exception {
		preCondition();
		login();
		 WebElement shoppingCart = driver.findElement(By.xpath("//span[text()='Shopping cart']"));
		 if (shoppingCart.isDisplayed()) {
			 System.out.println("Shopping cart link is visible");
		 }
		 else {
			logout();
			 postCondition();
			 throw new Exception("Shopping cart link is not visible");
		 }
		 shoppingCart.click();
		 logout();
		 postCondition();

	}         
}
