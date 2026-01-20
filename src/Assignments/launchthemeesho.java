package Assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class launchthemeesho {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.meesho.com");
		Thread.sleep(2000);
		driver.close();
		
	}

}
