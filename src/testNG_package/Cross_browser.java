package testNG_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Cross_browser 
{
	
	WebDriver driver;   //WebDriver is an interface which holds ChromeDriver,FirefoxDriver,EdgeDriver
	
	@Parameters("browser")
	@BeforeTest
	
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
	    	driver=new ChromeDriver();
		    System.out.println("Google Chrome opened");
		}
		
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
			System.out.println("Edge browser loaded successfully");
		}
		
		else 
		{
			driver=new FirefoxDriver();
			System.out.println("Firefox browser opened");
		}
		
	}
	
	@Test
	public void display()
	{
		driver.get("https://www.facebook.com/");
	}

}
