package JavaPrograms;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateRandom {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
	//    WebElement source = driver.findElement(By.id("node"));
	    WebElement target = driver.findElement(By.id("droparea"));
	//    act.dragAndDrop(source, target).perform();
	    
	    Random r = new Random();
	    for (int i=0; i<9; i++) {
	    	int num = r.nextInt(1,4);
	    	WebElement source = driver.findElement(By.xpath("//div[@id='dragarea']/div["+num+"]/img"));
	    	act.dragAndDrop(source, target).perform();
	    	Thread.sleep(2000);
	    }
	    Thread.sleep(2000);
	    List<WebElement> droparea = driver.findElements(By.xpath("//div[@id='droparea']/img"));
	      int s=0,a=0,sel=0;
	    for (WebElement web : droparea) {
	      if (web.getAttribute("id").equals("angular")) {
	    	  s++;
	      }
	      else if (web.getAttribute("id").equals("mongo")) {
	    	  a++;
	      }
	      else {
	    	  sel++;
	      }
	    }
		 System.out.println("S Symbol :" +s);
		 System.out.println("Auto Symbol :" +a);
		 System.out.println("Selenium Symbol :" +sel);
		 
		Thread.sleep(5000);
		driver.quit();
		
	}

}
