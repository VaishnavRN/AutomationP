package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandling {
WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dropdownHandling()
	{
		WebElement dayDetails=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		Select day= new Select(dayDetails);
		day.selectByIndex(03);
		
		WebElement monthDetails=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]")); 
		Select month=new Select(monthDetails);
		month.selectByValue("10");
		
		WebElement yearDetails=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]")); 
		Select year=new Select(yearDetails);
		year.selectByVisibleText("2005");
	}

}
