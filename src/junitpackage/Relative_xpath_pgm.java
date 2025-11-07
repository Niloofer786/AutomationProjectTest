package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_xpath_pgm 
{
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void login()
	{
		WebElement uname=driver.findElement(By.xpath("//input[@id=\"email\"]"));
		uname.sendKeys("LIya");
		
		WebElement password=driver.findElement(By.xpath("//input[@name=\"pass\"]"));
		password.sendKeys("1254");
		
		WebElement loginbutton=driver.findElement(By.xpath("//button[@name=\"login\"]"));
		loginbutton.click();
		System.out.println("Login successfully");
		
	}
}
