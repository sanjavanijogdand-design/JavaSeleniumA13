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

public class FlipcartmouseHoveringScreenshot {
	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		Actions act = new Actions(driver);
		WebElement fashion = driver.findElement(By.xpath("//div[contains(@aria-label,'Fashion')]"));
		act.moveToElement(fashion).perform();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\automation testing\\src\\ScreenShotSaver\\flipcart.png");
		FileHandler.copy(from, to);
		Thread.sleep(3000);
		driver.quit();

	}

}
