package ClassTask;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class OmayoBlogspotTask {
	public static void main(String[] args) throws InterruptedException {
		//ChromeOptions options = new ChromeOptions();
		//options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://omayo.blogspot.com/");
		driver.findElement(By.xpath("//button[text()='Dropdown']")).click();
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		driver.navigate().to("https://omayo.blogspot.com/");
		driver.findElement(By.id("timerButton")).click();
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.accept();
		Thread.sleep(2000);
		driver.quit();	
	}

}
