package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragNDropPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://testautomationcentral.com/demo/drag_and_drop.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dragNdrop() throws InterruptedException
	{
		Actions act=new Actions(driver);
		WebElement sourCe=driver.findElement(By.id("draggable"));
		WebElement destInation=driver.findElement(By.id("droppable"));
		Thread.sleep(2000);
		act.dragAndDrop(sourCe, destInation).perform();
		
		WebElement dropMag=driver.findElement(By.id("drop-message"));
		String dropTxt=dropMag.getText();
		System.out.println(dropTxt);
	}

}
