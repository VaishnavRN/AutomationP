package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffVerify {
WebDriver driver;
	
	@Before
	public void steUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void loGin()
	{
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("abcde");
		
		
	}

}

