package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseEventsPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void mouseClick() throws InterruptedException
	{
		Actions ob= new Actions(driver);
		WebElement rightClick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		ob.contextClick(rightClick).perform();
		Thread.sleep(2000);
		WebElement clIck=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[7]"));
		clIck.click();
		driver.switchTo().alert().accept();
		
		WebElement dbClick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		ob.doubleClick(dbClick).perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
	}

}
