package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbVerify {
	WebDriver driver;
	
	@Before
	public void steUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void loGin()
	{
		driver.findElement(By.name("email")).sendKeys("abd@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("abc1234");
		
	}

}
