package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadPopUpOfNaukariPage {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?");
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("Sanjiwani Ravikant Jogdand");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("sanjivanijogdand188@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("Sanju@1432");
		Thread.sleep(1000);
		driver.findElement(By.id("mobile")).sendKeys("7798157494");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//p[text()='  I have work experience (excluding internships)']")).click();
		Thread.sleep(1000);
		WebElement fileupload = driver.findElement(By.xpath("//input[@type='file']"));
		fileupload.sendKeys("C:\\Users\\Laptop house\\Downloads\\Sanjiwani Jogdand.pdf");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Register now']")).click();
		Thread.sleep(2000);
		
	}

}
