package testngpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AssertionPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void assertIon()
	{
		String actTtle=driver.getTitle();
		//System.out.println(actTtle);
		String expTtle="Rediffmail Free ";
		Assert.assertEquals(expTtle, actTtle);
		System.out.println("hello");
	}

}
