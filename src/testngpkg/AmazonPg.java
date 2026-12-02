package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver =new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	
	@Test
	public void amaZon() throws InterruptedException
	{
		Actions act=new Actions(driver);
		Thread.sleep(2000);
		WebElement mobiLe=driver.findElement(By.xpath("//*[@id=\"nav-xshop\"]/ul/li[2]/div/a"));
		mobiLe.click();
		Thread.sleep(2000);
		WebElement mobileAccess=driver.findElement(By.xpath("//*[@id=\"s-refinements\"]/div[1]/ul/li[3]/span"));
		mobileAccess.click();
		Thread.sleep(3000);
		//act.scrollByAmount(0, 500).perform();
		WebElement airPods=driver.findElement(By.xpath("//*[@id=\"acsProductBlockV2-0\"]/a/div[2]/div[2]/span/span[2]"));
		act.scrollToElement(airPods).perform();
		Thread.sleep(3000);
		airPods.click();
		WebElement carT=driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]"));
		carT.click();
	}

}
