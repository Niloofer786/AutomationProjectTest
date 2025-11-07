package junitpackage;

import java.io.File;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Element_screenshot 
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
	public void locate() throws Exception
	{
		WebElement btn=driver.findElement(By.xpath("//button[@name=\"login\"]"));
	    File s=	btn.getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(s,new File("./screenshot/loginbutton.png"));
	    System.out.println("Screen shot saved succesfully");
	    
	    
	}

}
