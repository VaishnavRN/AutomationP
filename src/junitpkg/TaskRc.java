package junitpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskRc {
	
	WebDriver driver;
	String link="https://keralaproperty.in/";
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkSuccess() throws URISyntaxException, MalformedURLException, IOException
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
	    System.out.println("Total links: "+li.size());
	    
	    for(WebElement link : li)
	    {
	    	String url= link.getAttribute("href");
	    	String text = link.getText();
	    	System.out.println(text+"--------->"+url);
	    	
	    	URI ob=new URI(url);
	    	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	    	int code=con.getResponseCode();
	    	
	    	if(code >=400)
	    	{
	    		System.out.println("broken: " + text + "------->" + url + "(" + code + ")");
	    	}
	    	else
	    	{
	    		System.out.println("success: " + text + "------->" + url + "(" + code + ")");
	    	}
	    }
	}
	@After
	public void  tearDown()
	{
		driver.close();
	}
}


