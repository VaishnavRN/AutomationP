package testngpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class KeralaTest {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void keralaProperty()
	{
		
		String homeTtle=driver.getTitle();
		System.out.println(homeTtle);
		
		Actions act=new Actions(driver);
		
		WebElement proPerties= driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
		act.moveToElement(proPerties).build().perform();
		WebElement place=driver.findElement(By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
		place.click();
		WebElement viewDetails=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[1]/div/div/div[1]/div/div/a"));
		act.scrollToElement(viewDetails).perform();
		viewDetails.click();
		
		//quickContact
		
		WebElement userName=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[1]/input"));
		userName.sendKeys("rahul");
		WebElement phoneNum=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[2]/input"));
		phoneNum.sendKeys("7890647352");
		WebElement userMail=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[3]/input"));
		userMail.sendKeys("rahul@gmail.com");
		WebElement quickMessage=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[4]/textarea"));
		quickMessage.sendKeys("hello");
		WebElement sendBtn=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/input"));
		sendBtn.click();
		
		WebElement logo=driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
		boolean logoVrf=logo.isDisplayed();
		Assert.assertTrue(logoVrf, "logo is not displayed");
		
		
	}

}
