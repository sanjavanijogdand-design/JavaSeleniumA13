package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyUsingTitle {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		String expected_title="Demo Web Shop";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_title = driver.getTitle();
        if(expected_title.equals(actual_title)) {
        	System.out.println("I am in targeted webpage");
        	driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@type='radio'])[1]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@value='57'])")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@value='1'])")).clear();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@value='1'])")).sendKeys("3");
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@value='Add to cart'])")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("//a[contains(text(),'Shopping cart')]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("//button[contains(@id,'checkout')]")).click();
    		Thread.sleep(1000);
			System.out.println("TestCase is pass");
        	
        }
		
        else {
        	System.out.println("I am not in targetet webpage");
        	driver.close();
			throw new Exception("TestCase is fail");
        }
        Thread.sleep(3000);
        driver.close();
	}

}
