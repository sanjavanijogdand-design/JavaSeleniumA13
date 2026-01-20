package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class className {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	//WebElement register = driver.findElement(By.className("ico-register"));
	//register.click();
	//WebElement searchfield = driver.findElement(By.className("search-box-text"));
	//searchfield.sendKeys("Mobile");
	driver.findElement(By.name("q")).sendKeys("Chocolate");
	Thread.sleep(2000);
	driver.findElement(By.id("pollanswers-3")).click();
    Thread.sleep(2000);
	driver.close();
	
	
}
}
