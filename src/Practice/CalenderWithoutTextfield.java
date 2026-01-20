package Practice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderWithoutTextfield {
	 public static void main(String[] args) throws InterruptedException {

	        LocalDate todayDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	        // Future date +120 days
	        LocalDate plusDates = todayDate.plusDays(120);
	        String plusDays = plusDates.format(formatter);
	        System.out.println("Future Date: " + plusDays);

	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");
	        ChromeDriver driver = new ChromeDriver(options);

	        driver.manage().window().maximize();
	        driver.get("https://www.easemytrip.com/");
	        Thread.sleep(2000);

	        // Click departure calendar
	        driver.findElement(By.id("dvfarecal")).click();
	        Thread.sleep(2000);

	        // Select today's date (works because id contains dd/MM/yyyy)
	        driver.findElement(By.xpath("//li[contains(@id,'" + todayDate.format(formatter) + "')]")).click();
	        Thread.sleep(2000);

	        // Open return calendar
	        driver.findElement(By.id("divRtnCal")).click();
	        Thread.sleep(2000);

	        // Keep clicking Next until future date is found
	        while (true) {
	            try {
	                driver.findElement(By.xpath("//li[contains(@id,'" + plusDays + "')]")).click();
	                System.out.println("Selected return date: " + plusDays);
	                Thread.sleep(2000);
	                driver.quit();
	                break;
	            } catch (Exception e) {
	                driver.findElement(By.id("img2Nex")).click(); // next month
	                Thread.sleep(1000);
	            }
	        }
	    }
	}


