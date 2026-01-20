package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUpTask  {
	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://demo.automationtesting.in/Alerts.html");
	Thread.sleep(2000);
//Simple Alert PopUp
	//driver.findElement(By.xpath("//a[text()='Alert with OK ']")).click();
	driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
	Thread.sleep(1000);
	Alert alt = driver.switchTo().alert();
	alt.accept();
//Confirmation Alert PopUp
	driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
	Thread.sleep(1000);
	System.out.println(alt.getText());
	alt.dismiss();
//Prompt Alert PopUp
	driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
	Thread.sleep(1000);
	alt.sendKeys("sanju");
	System.out.println(alt.getText());
	alt.accept();
	
	Thread.sleep(5000);
	driver.close();
		
		
	}

}
