package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ShoppingCartBySelectMethod {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("Email")).sendKeys("sanjavanijogdand@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("Password")).sendKeys("Pappa#1234");
		Thread.sleep(1000);
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		Thread.sleep(1000);
		
		List<WebElement> addCart=driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for(WebElement web : addCart) {
			web.click();
			Thread.sleep(1000);
		
		
		
		
		WebElement singleSelect = driver.findElement(By.id("product_attribute_5_7_1"));
		Select sel=new Select(singleSelect);
		
	
		sel.selectByIndex(4);
		Thread.sleep(1000);
		
		
		
		WebElement multiSelect = driver.findElement(By.id("product_attribute_28_7_10"));
		Select add = new Select(multiSelect);
		
		sel.selectByIndex(1);
		
		
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		}
		
		List<WebElement> prices=driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		List<WebElement> removeProduct = driver.findElements(By.name("removefromcart"));
		
		double maxPrice = 0;
		int maxIndex = 0;
		
		for(int i=0; i<prices.size(); i++) {
			double price = Double.parseDouble(prices.get(i).getText());
			if (price > maxPrice) {
				maxPrice = price ;
				maxIndex = i;
			
			}
		}
		
		removeProduct.get(maxIndex).click();
		driver.findElement(By.name("updatecart")).click();
		
		System.out.println("Removed product with highest price:" +maxPrice);
		Thread.sleep(5000);
		driver.close(); 
		
		
	}
	
}
