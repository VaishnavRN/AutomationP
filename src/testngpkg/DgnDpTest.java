package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DgnDpTest {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dragNdrop() throws InterruptedException
	
	{
		Actions act=new Actions(driver);
		WebElement amount1=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement amount2=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement banK=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement saleS=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement account1=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement account2=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement bAmount=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		WebElement sAmount=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		
		Thread.sleep(3000);
		
		act.dragAndDrop(amount1, sAmount);
		act.dragAndDrop(amount2, bAmount);
		act.dragAndDrop(banK, account1);
		act.dragAndDrop(saleS, account2);
		act.perform();
		
		WebElement perfectBtn=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		String btnTxt=perfectBtn.getText();
		System.out.println(btnTxt);
		
	}
}
