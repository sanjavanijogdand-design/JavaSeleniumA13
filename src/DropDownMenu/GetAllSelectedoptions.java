package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedoptions {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Laptop%20house/Downloads/demo-1%20(1).html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel=new Select(singleSelect);
		
		sel.selectByIndex(5);
		sel.deselectByValue("jgr");
		sel.deselectByVisibleText("BMW");
		sel.deselectByIndex(6);
		
		List<WebElement> getAll =sel.getAllSelectedOptions();
		for(WebElement web : getAll ) {
			System.out.println("web.getText");
			
		}
		
		
		
		
	}

}
