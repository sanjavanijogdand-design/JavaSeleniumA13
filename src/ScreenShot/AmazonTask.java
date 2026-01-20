package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class AmazonTask {
	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in");
		driver.findElement(By.xpath("//form[contains(@method,'get')]")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Bike");
		driver.findElement(By.id("nav-search-submit-button")).click();
		Actions act = new Actions(driver);
		WebElement scroll = driver.findElement(By.xpath("//div[@data-cy='reviews-block']"));
        act.scrollToElement(scroll).perform();
        TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\automation testing\\src\\ScreenShotSaver\\Amazon.png");
		FileHandler.copy(from, to);
		Thread.sleep(3000);
		driver.quit();

	}

}
