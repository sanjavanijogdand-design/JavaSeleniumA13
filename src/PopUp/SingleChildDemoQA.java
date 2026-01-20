package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleChildDemoQA {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/browser-windows");
		String parentHandle = driver.getWindowHandle();
		System.out.println(parentHandle);
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(2000);
		Set<String> childs = driver.getWindowHandles();
		System.out.println(childs);
		for (String str : childs) {
			driver.switchTo().window(str);
			Thread.sleep(2000);
			
		}
		String newTab = driver.findElement(By.id("sampleHeading")).getText();
		System.out.println(newTab);
		
		
	}

}
