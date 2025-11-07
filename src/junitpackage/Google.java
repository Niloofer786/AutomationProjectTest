package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google
{
	ChromeDriver driver;

	@Before
	public void setup()
	{
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com/");
	}
	
	@Test
	public void titleverify()
	{
		String actualtitle=driver.getTitle();
		System.out.println("Title is : "+actualtitle);
		String expectedtitle="google";
		if(actualtitle.equals(expectedtitle))
		{
			System.out.println("Title matches");
		}
		else
		{
			System.out.println("Doesn't match the title");
		}
	}
	
	@After
	public void teardown()
	{
		driver.close();
	}
}
