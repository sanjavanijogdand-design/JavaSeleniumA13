package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiftcartTaskByFindElements {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		Thread.sleep(2000);
		List<WebElement> Addtocart=driver.findElements(By.xpath("//input[@value='Add to cart']"));
		Thread.sleep(2000);
		for(WebElement web : Addtocart) {
			web.click();
			Thread.sleep(2000);
			driver.findElement(By.className("recipient-name")).sendKeys("Saurabh bande");
			Thread.sleep(1000);
			driver.findElement(By.className("sender-name")).sendKeys("Sanjiwani Jogdand");
			Thread.sleep(1000);
			
			List<WebElement> recEmail = driver.findElements(By.className("recipient-email"));
			if(recEmail.size() > 0) {
				recEmail.get(0).sendKeys("Saurabhbande@gmail.com");
				
			}
				Thread.sleep(1000);
				
			List<WebElement> senderEmail = driver.findElements(By.className("sender-email"));
				if(senderEmail.size() > 0) {
					senderEmail.get(0).sendKeys("Sanjavanijogdand@gmail.com");
				
			}
				Thread.sleep(1000);
				
			driver.findElement(By.className("message")).sendKeys("Happy birthday dear!");
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			Thread.sleep(2000);
			driver.navigate().back();
			
		}
		Thread.sleep(3000);
		driver.close();
		
	}

}
