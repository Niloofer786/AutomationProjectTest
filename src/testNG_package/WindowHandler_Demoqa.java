package testNG_package;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandler_Demoqa
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
	}

	@Test
	public void test()
	{
		WebElement newtab=driver.findElement(By.xpath("//button[@id=\"tabButton\"]"));
		newtab.click();
		
		ArrayList<String> ntab=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(ntab.get(1));
		System.out.println("Success");
	}
	
    @AfterTest public void teardown() 
	  
	  { 
		  driver.close();
	  }
	 
}
