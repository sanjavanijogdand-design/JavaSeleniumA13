package ClassTask;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownDatePicker {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/datePick");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Dropdown DatePicker']")).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement datePicker = driver.findElement(By.xpath("//input[@type='text']"));
		js.executeScript("arguments[0].value='12/12/2025';", datePicker);
		Thread.sleep(2000);
		
		
		
		//driver.findElement(By.xpath("//a[text()='Icon Trigger']")).click();
		
	}

}
