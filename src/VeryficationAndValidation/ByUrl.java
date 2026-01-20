package VeryficationAndValidation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByUrl {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com" ;
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_url = driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) {
			System.out.println("I am in targeted webpage");
			driver.findElement(By.xpath("//a[@class='ico-register']")).click();
			System.out.println("TestCase is pass");
		}
		else {
			System.out.println("I am not in targeted webpage");
			driver.close();
			throw new Exception("TestCase is fail");
		}
		Thread.sleep(5000);;
		driver.close();
		
			
		
	}

}
