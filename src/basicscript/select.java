package basicscript;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class select {
	WebDriver driver;

	@Test(enabled = false)
	public void sample() throws AWTException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/poulo/OneDrive/Desktop/frame2.html");
		WebElement email = driver.findElement(By.name("cpwd"));
		System.out.println(email.getAccessibleName());
		System.out.println(email.getDomAttribute("type"));
		System.out.println(email.getDomProperty("input"));

		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_WINDOWS);
		bot.keyPress(KeyEvent.VK_PRINTSCREEN);
		Thread.sleep(2000);
		bot.keyRelease(KeyEvent.VK_WINDOWS);
		bot.keyRelease(KeyEvent.VK_PRINTSCREEN);
	}

	@Test
	public void logo() 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.fb.com");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement ele = driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.id("pass")));
		ele.sendKeys("Admin");
		
	}

}
