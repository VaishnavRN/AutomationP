package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleV {
	WebDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
	}
	
	@Test
	public void Titleverify()
	{
		String actTitle=driver.getTitle();
		if(actTitle.equals("Google")) {
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test Failed");
		}
	
	}
	
	@After
	public void tearDown()
	{
	driver.quit();
	}

}