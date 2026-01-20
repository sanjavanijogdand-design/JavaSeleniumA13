package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectAllOptions {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Laptop%20house/Downloads/demo-1%20(1).html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel=new Select(singleSelect);
		
		        // getOptions method
		List<WebElement> options = sel.getOptions();
		int i=0;
		for(WebElement web : options ) {
			sel.selectByIndex(i++);
			Thread.sleep(2000);
		}
		
		Thread.sleep(2000);
		driver.close();
	}

	}


