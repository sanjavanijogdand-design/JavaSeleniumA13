package WebElementVerification;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyLoginLinkByTitle {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		String expected_title="Tricentis Demo Web Shop";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get(expected_url);
		String actual_title = driver.getTitle();
        if(expected_title.equals(actual_title)) {
        	System.out.println("I am in targated webpage");
        	driver.findElement(By.xpath("//a[@class='ico-login']"));
        	System.out.println("TestCase is pass");	
        }
        else {
        	System.out.println("I am not in targetet webpage");
        	driver.close();
			throw new Exception("TestCase is fail");
        }
        
		 Thread.sleep(2000);
		 driver.close();
	}

}
