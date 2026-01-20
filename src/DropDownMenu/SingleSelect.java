package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Laptop%20house/Downloads/demo-1%20(1).html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel=new Select(singleSelect);
		sel.selectByVisibleText("BMW");
		Thread.sleep(2000);
		sel.selectByValue("jgr");
		Thread.sleep(2000);
		sel.selectByIndex(7);
		Thread.sleep(2000);
		                //UnsupportedOperationException (deSelect methods)
		//sel.deselectByVisibleText("BMW");
		//Thread.sleep(2000);
		//sel.deselectByValue("jgr");
		//Thread.sleep(2000);
		//sel.deselectByIndex(7);
		
		            // isMultiple method
		if(sel.isMultiple()) {
			System.out.println("given DropDown is Multi Select");
			sel.deselectByIndex(7);
		}
		
		else {
			System.out.println("given DropDown menu is Single select");
		}
		Thread.sleep(4000);
		driver.close();
		
		
		
	}

}
