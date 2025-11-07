package junitpackage;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_pgm 
{
	ChromeDriver driver;
	@Before
	public void setuppage()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshot() throws IOException
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);  //cast the driver to TakesScreenshot in order to access the getScreenshotAs() method.
		FileHandler.copy(s,new File("C:\\Users\\Thoshiba\\Desktop\\selenium works\\screenshot\\fblogin.jpg"));
		System.out.println("Screen shot saved successfully");
	}

}
