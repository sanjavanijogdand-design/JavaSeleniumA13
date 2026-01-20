package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Tc_001 extends BaseClass {
	public static void main(String[] args) throws Exception {
		String expected_data="mobile";
		preCondition();
		Thread.sleep(1000);
		login();
		Thread.sleep(1000);
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
		searchField.sendKeys(expected_data);
		Thread.sleep(2000);
		String actual_data=searchField.getAttribute("value");
		if(expected_data.equals(actual_data)) {
			System.out.println("Data is same and TestCase is pass");	
		}
		else { 
			logout();
			postCondition();
			
			throw new Exception("Data is not same and TestCase is fail");
			
		}
		logout();
		postCondition();
			
	}

}
