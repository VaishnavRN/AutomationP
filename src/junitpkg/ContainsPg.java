package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsPg {
WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void locatorMthd()
	{
		WebElement userName=driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		userName.sendKeys("abcvs");
		
	    WebElement chooseMail=driver.findElement(By.xpath("//input[contains(@name,'login')]"));
	    chooseMail.sendKeys("abc@gmail");
	    
	    WebElement checkBttn=driver.findElement(By.xpath("//input[@value='Check availability']"));
	    String btnText=checkBttn.getAttribute("value");
	    System.out.println(btnText);
	    
	    WebElement homePg=driver.findElement(By.xpath("//a[@title='Rediff Home']"));
	    String titLe=homePg.getText();
	    System.out.println(titLe);
		
		
	}

}
