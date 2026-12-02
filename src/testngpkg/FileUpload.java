package testngpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fileUpload() throws AWTException
	{
		WebElement uploadBtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span"));
		uploadBtn.click();
		fileUpload("\"C:\\Users\\hp\\OneDrive\\Desktop\\REPORT 1.docx\"");
	}

	private void fileUpload(String p) throws AWTException {
		
		StringSelection str=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot rob=new Robot();
		rob.delay(2000);
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.delay(2000);
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		rob.delay(2000);
		
		WebElement submitBtn=driver.findElement(By.xpath("//*[@id=\"processTaskTextBtn\"]"));
		submitBtn.click();
		
		
		
	}

}
