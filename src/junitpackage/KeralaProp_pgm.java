package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaProp_pgm 
{
 
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		driver.findElement(By.id("ulogin")).sendKeys("Manuu");
		driver.findElement(By.id("upass")).sendKeys("Manuu");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	@After
	public void teardown()
	{
		driver.close();
	}
}
