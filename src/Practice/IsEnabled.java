package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {
	public static void main(String[] args) throws Exception {
		String expected_ur = "https://demowebshop.tricentis.com/";
		String expected_title = "Demo Web Shop";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_ur);
		String actual_title = driver.getTitle();
		if(expected_title.equals(actual_title)) {
			System.out.println("I am in targeted page");
			
		}
		else {
			System.out.println("I am not in targeted page");
		}
		
		WebElement login = driver.findElement(By.xpath("//a[@class='ico-login']"));
		if(login.isEnabled()) {
			login.click();	
			System.out.println("Login link is enabled");
		}
		else {
			driver.close();
			throw new Exception("Login link is nat enabled");
		}
		
		Thread.sleep(3000);
		driver.close();
	}

}
