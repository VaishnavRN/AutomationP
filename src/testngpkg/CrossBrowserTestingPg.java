package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTestingPg {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeTest
	public void setUp(String p)
	{
		if(p.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(p.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver= new FirefoxDriver();
		}
	}
	@Test
	public void openSite()
	{
		driver.get("https://www.google.com/");
		WebElement srchBx=driver.findElement(By.name("q"));
		srchBx.sendKeys("books",Keys.ENTER);
	}

}
