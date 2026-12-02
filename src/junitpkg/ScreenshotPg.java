package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotPg {
	WebDriver driver;
	
	@Before
	public void setUp() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	
	@Test
	public void ssTest() throws IOException
	{
		WebElement srchBttn=driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
		File s=srchBttn.getScreenshotAs(OutputType.FILE);
		//FileHandler.copy(s, new File("C:\\Users\\hp\\Downloads\\vaishnav\\software_testing//SrchBtton.png"));
		FileHandler.copy(s, new File("./ScreenShots/srchBttn.png"));
		
		File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("./ScreenShots/fullPage.png"));
	}

}
