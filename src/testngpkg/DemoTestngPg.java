package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoTestngPg {
	@BeforeTest
	public void bfrTst()
	{
		System.out.println("browser opening");
	}
	@BeforeMethod
	public void bfrMthd()
	{
		System.out.println("url loading");
	}
	@Test(priority = 2, enabled = true)
	public void test1()
	{
		System.out.println("Test 1");
	}
	@Test(priority = 1 ,invocationCount = 3, groups = {"smoke","sanity"})
	public void test2()
	{
		System.out.println("Test 2");
	}
	//dependsOnMethods="test1" ,
	@Test( groups = "smoke")
	public void test3()
	{
		System.out.println("Test 3");
	}
	@Test(groups = "smoke")
	public void test4()
	{
		System.out.println("Test 4");
	}
	@AfterMethod
	public void aftrMthd()
	{
		System.out.println("report & proof");
	}
	@AfterTest
	public void tearDown()
	{
		System.out.println("close browser");
	}

}
