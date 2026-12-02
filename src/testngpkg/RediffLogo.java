package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RediffLogo {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void displayAssert()
	{
		WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		boolean logoVrf=logo.isDisplayed();
		SoftAssert soft=new SoftAssert();
		soft.assertTrue(logoVrf);
		
		WebElement rdBtn=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]"));
		boolean rdBT=rdBtn.isSelected();
		soft.assertTrue(rdBT);
		soft.assertAll();
	}

}
