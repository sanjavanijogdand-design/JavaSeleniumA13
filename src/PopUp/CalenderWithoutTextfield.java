package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderWithoutTextfield {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(1000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("trd_2_16/12/2025")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[@id='trd_1_13/04/2026']")).click();
	    Thread.sleep(3000);
	    driver.close(); 
	}

}
