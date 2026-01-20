package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessMode {
	public static void main(String[] args) throws InterruptedException {
		String register_url = "https://demowebshop.tricentis.com/register";
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		String actual_url = driver.getCurrentUrl();
		if(register_url.equals(actual_url)) {
			System.out.println("successfully entered into the register page and TestCase is pass");
		}
		else {
			driver.close();
			System.out.println("Enter into register page is Unsuccessfull and TestCase is fail");
		}
		driver.close();
		
	}
}
