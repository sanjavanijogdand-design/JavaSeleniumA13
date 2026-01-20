package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification_01 {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		String expected_title = "Demo Web Shop";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_title = driver.getTitle();
		if (expected_title.equals(actual_title)) {
			System.out.println("I am in targeted Webpage");
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			System.out.println("TestCase is pass");
			Thread.sleep(2000);
		}
		else {
			System.out.println("I am not in targeted webpage");
			driver.close();
			throw new Exception("TestCase is fail");
		}
		
		Thread.sleep(2000);
		driver.close();
	}

}
