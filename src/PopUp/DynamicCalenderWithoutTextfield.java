package PopUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DynamicCalenderWithoutTextfield {
	public static void main(String[] args) throws InterruptedException {
		
LocalDate date = LocalDate.now();
		
		//Date formatter
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		//Today date
		String todayDate = date.format(formatter);
		System.out.println(todayDate);
		
		//Date after 120 days
		LocalDate plus = date.plusDays(120);
		String plusDays = plus.format(formatter);
		System.out.println(plusDays);	
	
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(1000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[contains(@id,'"+todayDate+"')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(1000);
		
		
		driver.findElement(By.xpath("//li[contains(id,'"+plusDays+"')]")).click();
		Thread.sleep(2000);
		driver.close();
	}

}
