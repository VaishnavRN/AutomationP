package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPg {
	WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/hp/Downloads/vaishnav/Alert.html");
		driver.manage().window().maximize();
	}
	@Test
	public void alertTest()
	{
		WebElement alertBox=driver.findElement(By.xpath("html/body/input[1]"));
		alertBox.click();
		//driver.switchTo().alert().accept();
		Alert a=driver.switchTo().alert();
		String alertText=a.getText();
		System.out.println(alertText);
		a.accept();
		//a.dismiss();
		
		WebElement userName=driver.findElement(By.xpath("html/body/input[2]"));
		userName.sendKeys("vaishnav");
		WebElement lastName=driver.findElement(By.xpath("html/body/input[3]"));
		lastName.sendKeys("RN");
		WebElement subBtn=driver.findElement(By.xpath("html/body/input[4]"));
		subBtn.click();
	}

}
