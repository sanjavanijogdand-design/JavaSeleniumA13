package Assignments;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspMultipleHandlePopUp {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(1000);

        driver.get("https://demoapps.qspiders.com/");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//section[text()='Popups']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
        Thread.sleep(2000);


        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                System.out.println("Window Title: " + driver.getTitle());

                // Correct locators
                List<WebElement> products = driver.findElements(By.cssSelector(".product-title"));
                List<WebElement> prices = driver.findElements(By.cssSelector(".price"));

                for (int i = 0; i < products.size(); i++) {
                    System.out.println("Product Name: " + products.get(i).getText());
                    System.out.println("Price: " + prices.get(i).getText());
                }

                System.out.println("============");
            }
        }

        // Return to parent and close
        driver.switchTo().window(parentWindow);
        Thread.sleep(2000);
        driver.quit();
    }
}
