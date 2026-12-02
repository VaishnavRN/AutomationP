package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoPg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String actTitle=driver.getTitle();
		String value="Google";
		
		if(actTitle.equals(value))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}

		System.out.println(actTitle);
	}

}
