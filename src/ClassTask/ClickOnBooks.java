package ClassTask;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnBooks {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//a[@href='/books']")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[contains(@class,'search-box-text')]")).click();
		Thread.sleep(3000);
		driver.close();
		
		
	}

}
