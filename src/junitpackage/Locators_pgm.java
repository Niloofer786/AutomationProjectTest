package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_pgm 
{
	
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		System.out.println("Log in page ");
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com"); //By is a class which holds locators
		driver.findElement(By.name("pass")).sendKeys("Nilu");
		driver.findElement(By.name("login")).click();
				
	}
	
	

}
