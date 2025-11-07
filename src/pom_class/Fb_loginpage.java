package pom_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fb_loginpage
{
	WebDriver driver; //instance variable
	
	//object repository without using page factory
	//This projrct is run using corresponding test page ie,fb_login_test
	By fbemail=By.id("email");
	By fbpwd=By.id("pass");
	By login=By.name("login");
	
	//constructor
	public Fb_loginpage(WebDriver driver)
	{
		this.driver=driver;  //assign value to the instance variable that is,assign value to driver
	}
	
	public void setvalues(String email,String password)
	{
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpwd).sendKeys(password);
		
	}
	
	public void login()
	{
		driver.findElement(login).click();
	}

}
