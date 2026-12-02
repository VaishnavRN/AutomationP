package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNamePg {
WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_7hz2t19t5c_e&adgrpid=155259815513&hvpone=&hvptwo=&hvadid=825671333480&hvpos=&hvnetw=g&hvrand=11980536327142009112&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040212&hvtargid=kwd-10573980&hydadcr=14453_2479342&mcid=4c22dcdee2bf3a71b0b832c5c4ba9c17&hvocijid=11980536327142009112--&hvexpln=nav&gad_source=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void locatorMthd()
	{
	    List<WebElement> li=driver.findElements(By.tagName("a"));
	    System.out.println("Total links: "+li.size());
	    
	    for(WebElement link : li)
	    {
	    	String url= link.getAttribute("href");
	    	String text = link.getText();
	    	System.out.println(text+"--------->"+url);
	    }
	}
	
	@After
	public void tearDown()
	{
		driver.close();
	}

}
