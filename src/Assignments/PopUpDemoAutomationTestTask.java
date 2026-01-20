package Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUpDemoAutomationTestTask {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
		Alert alt = driver.switchTo().alert();
		alt.sendKeys("Sanjiwani");
		//System.out.println(alt.getText());
		Thread.sleep(4000);
		alt.accept();
		Thread.sleep(3000);
		
		String resultText = driver.findElement(By.id("demo1")).getText();
		
		System.out.println("Prompt Result Text: " + resultText);
		
		 if (resultText.contains("Sanjiwani")) {
	            System.out.println("Test Passed: Name was successfully passed to alert box.");
	        } else {
	            System.out.println("Test Failed: Name was NOT passed correctly.");
	        }
		driver.close();
		
	}

}
