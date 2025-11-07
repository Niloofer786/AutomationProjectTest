package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_Annotation 
{

	ChromeDriver driver;
	@Before
	public void setuppage()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void verifytitle()
	{
		String actualT=driver.getTitle();
		System.out.println("Title is : "+actualT);
		String expectedT="Facebook – log in or sign up";
		
		if(actualT.equalsIgnoreCase(expectedT))
		{
			System.out.println("Title Matches");
		}
		else
		{
			System.out.println("Not matching");
		}
			
	}
	@After
	public void teardown()
	{
		driver.close();
	}
}
