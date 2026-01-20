package VeryficationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByWebElement {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		try {
			driver.findElement(By.xpath("//h2[contains(text(),'Welcome to our store')]")).click();
			System.out.println("TestCase is pass");
		} catch (Exception e) {
			driver.close();
			throw new Exception("TestCase is fail");
			
			
		}
		
		Thread.sleep(4000);
		driver.close();
	}

}
