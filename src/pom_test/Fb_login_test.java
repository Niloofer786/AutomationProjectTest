package pom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pom_class.Fb_loginpage;

public class Fb_login_test 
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
		Fb_loginpage obj=new Fb_loginpage(driver);
		obj.setvalues("niloof@gma","12gf");
		obj.login();
	}

}
