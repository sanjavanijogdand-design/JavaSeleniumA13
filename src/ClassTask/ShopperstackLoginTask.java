package ClassTask;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperstackLoginTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(10000);
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(2000);
		driver.close();
	}

}
