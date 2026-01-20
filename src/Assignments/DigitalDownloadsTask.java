package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DigitalDownloadsTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		Thread.sleep(2000);
		WebElement album3rd = driver.findElement(By.xpath("//a[text()='3rd Album']/../../div[3]/div/span"));
		System.out.println(album3rd.getText());
		Thread.sleep(2000);
		WebElement Music2 = driver.findElement(By.xpath("//a[text()='Music 2']/../../div[3]/div/span"));
		System.out.println(Music2.getText());
		Thread.sleep(2000);
		WebElement music2 = driver.findElement(By.xpath("//a[text()='Music 2']/../../div[3]/div/span"));
		System.out.println(Music2.getText());
		Thread.sleep(2000);
		driver.close();
		
		
		
		
	}

}
