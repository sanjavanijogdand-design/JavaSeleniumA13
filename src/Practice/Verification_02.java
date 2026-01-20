package Practice;

import org.openqa.selenium.chrome.ChromeDriver;

public class Verification_02 {
	public static void main(String[] args) throws Exception {
		String expected_url = "https://demowebshop.tricentis.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_url = driver.getCurrentUrl();
		if (expected_url.equals(actual_url)) {
			System.out.println("I am in targeted page");
			System.out.println("Testcase is pass");
		}
		else { 
			System.out.println("I am not in taregted page");
			driver.close();
			throw new Exception("TestCase is fail");
		}
		Thread.sleep(3000);
		driver.close();
	}

}
