package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantaMonica {

WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void windowHandling() throws InterruptedException
	{
		Thread.sleep(10000);
		WebElement courSe=driver.findElement(By.xpath("//*[@id=\"menu-item-1128\"]/a"));
		courSe.click();
		
		ArrayList<String> allWindows=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(allWindows.get(1));
		
		String pageTitle=driver.getTitle();
		if(pageTitle.equalsIgnoreCase("search program"));
		{
			System.out.println(pageTitle);
		}
		driver.close();
		driver.switchTo().window(allWindows.get(0));
		
		Actions act=new Actions(driver);
		WebElement aboutUs=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[4]/a"));
		act.moveToElement(aboutUs).perform();
		
		WebElement proFile=driver.findElement(By.xpath("//*[@id=\"menu-item-82\"]/a"));
		proFile.click();
		WebElement caReer=driver.findElement(By.xpath("//*[@id=\"menu-item-1797\"]/a"));
		act.scrollToElement(caReer).perform();
		
		
		
		
		
		
		
		
	}
}
