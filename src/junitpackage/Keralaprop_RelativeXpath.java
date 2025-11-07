package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaprop_RelativeXpath 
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
		WebElement usename=driver.findElement(By.xpath("//input[@id=\"ulogin\"]"));
		usename.sendKeys("Mansiya");
		
		WebElement password=driver.findElement(By.xpath("//input[@id=\"upass\"]"));
		password.sendKeys("ni123");
		
		WebElement button=driver.findElement(By.xpath("//input[@id=\"sub_logbtn\"]"));
		button.click();
		
		System.out.println("Login succesfully");
	}

}
