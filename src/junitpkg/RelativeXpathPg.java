package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathPg {
	WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void locatorMthd()
	{
		WebElement userName=driver.findElement(By.xpath("//input[@id='ulogin']"));
		userName.sendKeys("abcvs");
		WebElement userPass=driver.findElement(By.xpath("//input[@id='upass']"));
		userPass.sendKeys("abc@123");
		WebElement loginButton=driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
		loginButton.click();
		
	}

}
