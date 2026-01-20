package basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	public static void main(String[] args) {
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//Maximize the browser
		driver.manage().window().maximize();
		//Enter into DemoWebShop
		driver.get("https://demowebshop.tricentis.com/");
		//close the browser
		driver.close();
		
	}

}
 