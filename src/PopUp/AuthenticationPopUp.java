package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopUp {
	public static void main(String[] args) throws InterruptedException, AWTException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");
		Thread.sleep(2000);
		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_D);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_M);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_I);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_N);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_D);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_M);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_I);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_N);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_D);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_M);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_I);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_N);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_D);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_M);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_I);
		Thread.sleep(1000);
		bot.keyRelease(KeyEvent.VK_N);
		 
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		
		driver.close();
	}

}
