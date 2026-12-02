package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RediffmailPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void keyBoard()
	{
		Actions act=new Actions(driver);
		WebElement fullName=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		fullName.sendKeys("Vaishnav R N");
		act.keyDown(fullName, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		act.keyDown(fullName, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		WebElement maIl=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input"));
		act.keyDown(maIl, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
	}

}
