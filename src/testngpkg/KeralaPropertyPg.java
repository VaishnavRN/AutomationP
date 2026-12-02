package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class KeralaPropertyPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"un" ,"pw"})
	@Test
	public void paraMeter(String usrName,String passWrd)
	{
		WebElement userName=driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
		userName.sendKeys(usrName);
		WebElement passWord=driver.findElement(By.xpath("//*[@id=\"upass\"]"));
		passWord.sendKeys(passWrd);
	}

}
