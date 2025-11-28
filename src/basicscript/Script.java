package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Script {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement day = driver.findElement(By.id("day"));
		Select s = new Select(day);
		if (s.isMultiple()) 
		{
			s.selectByIndex(9);
		}
		else {
			System.out.println("==its single select==");
		}

		s.selectByContainsVisibleText("27");
		driver.close();
	}

}
