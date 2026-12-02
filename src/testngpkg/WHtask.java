package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WHtask {
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dragNdrop() throws InterruptedException
	{
		String hmePage=driver.getWindowHandle();
		String homePage= driver.getTitle();
		System.out.println(homePage);
		
		WebElement linK=driver.findElement(By.xpath("/html/body/p[1]/a"));
		linK.click();
		
		
		//driver.get("https://demo.guru99.com/articles_popup.php");
		ArrayList<String> allWindows=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(allWindows.get(1));
		driver.getCurrentUrl();
		driver.getTitle();
		WebElement mailField=driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input"));
		Thread.sleep(2000);
		mailField.sendKeys("abc@gmail.com");
		Thread.sleep(2000);
		driver.switchTo().window(allWindows.get(0));
		
	}

}
