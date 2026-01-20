package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetFirstSelectedOption {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Laptop%20house/Downloads/demo-1%20(1).html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("multiple_cars"));
		Select sel=new Select(singleSelect);
		sel.selectByValue("jgr");
		sel.selectByVisibleText("BMW");
		sel.selectByIndex(3);
		WebElement options = sel.getFirstSelectedOption();
		String selectedText = options.getText();
		System.out.println("first selected option:" +selectedText);
		
		Thread.sleep(2000);
		driver.close();
		
		
	}

}
