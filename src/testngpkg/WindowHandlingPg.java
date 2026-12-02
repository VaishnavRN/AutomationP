package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlingPg {
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void windowHandling() throws InterruptedException
	{
		String keralaWindow =driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.in/");
		String amazonTle=driver.getTitle();
		System.out.println(amazonTle);
		Thread.sleep(2000);
		//driver.switchTo().window(keralaWindow);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		String amaZon=driver.getCurrentUrl();
		System.out.println(amaZon);
		
		ArrayList<String> allWindows=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(allWindows.get(0));
		
		
	}

}
