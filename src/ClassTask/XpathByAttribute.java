package ClassTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement register = driver.findElement(By.linkText("Register"));
		System.out.println("text in targeted webElement is :" +register.getText());
		WebElement poll = driver.findElement(By.xpath("//strong[text()='Community poll']"));
		System.out.println("text in targeted webElement is :" +poll.getText());
		Thread.sleep(5000);
		driver.close();
		
		
		
	}

}
