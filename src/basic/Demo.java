package basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static ChromeDriver driver = null;
	public void Precondition() {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
	}
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("sanjivanijogdand188@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Sani@1432");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void logout() {
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
	}
	public void postcondition() 
	{
		driver.quit();
	}

}

