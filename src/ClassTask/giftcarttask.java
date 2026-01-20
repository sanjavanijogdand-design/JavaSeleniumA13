package ClassTask;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class giftcarttask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Gift Cards")).click();
		Thread.sleep(2000);
		List<WebElement> allGiftCards = driver.findElements(By.cssSelector(".product-item"));
		for(int i=0; i<allGiftCards.size(); i++) {
			
			List<WebElement> addToCart = driver.findElements(By.cssSelector("input[value='Add to cart']"));
			for(int j=0; j<addToCart.size(); j++) {
				driver.findElement(By.className("recipient-name")).sendKeys("Saurabh bande");
				Thread.sleep(1000);
				driver.findElement(By.className("recipient-email")).sendKeys("saurabhbande@gmail.com");
				Thread.sleep(1000);
				driver.findElement(By.className("sender-name")).sendKeys("Sanjiwani Jogdand");
				Thread.sleep(1000);
				driver.findElement(By.className("sender-email")).sendKeys("sanjavanijogdand@gmail.com");
				Thread.sleep(1000);
				driver.findElement(By.className("message")).sendKeys("Wish you many many happy returns of day dear!");
				Thread.sleep(1000);
				addToCart.get(j).click();
				Thread.sleep(2000);
			}
		}
		
	System.out.println("All gift card added to cart successfully");
	}

}
