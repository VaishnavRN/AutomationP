package testngpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver =new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void softAssertion()
	{
		SoftAssert soft=new SoftAssert();
		String expTtle="Google";
		String actTtle=driver.getTitle();
		soft.assertEquals(expTtle, actTtle,"Title verification");
		System.out.println("hello");
		soft.assertAll();
	}

}
