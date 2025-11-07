package pom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pom_class.Fb_login_pagefactory;

public class Fb_login_pagefactory_Test 
{
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		Fb_login_pagefactory  obj=new Fb_login_pagefactory (driver);
		obj.setvalues("abc@gma","12gf");
		obj.login();
	}

}
