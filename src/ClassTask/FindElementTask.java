package ClassTask;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//Second way to find multiple element
		List<WebElement> links=driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		Thread.sleep(1000);
		for(WebElement web : links) {
			web.click();
			Thread.sleep(2000); 
			// to avoid stale element exception use navigate()
			driver.navigate().back();
		}
		Thread.sleep(2000);
		driver.close();
		
	}

}
