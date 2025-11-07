package data_driven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
              //VERY VERY IMPORTANT PROGRAM
public class Login_validaatn_pgm 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
		WebElement uname=driver.findElement(By.xpath("//input[@id=\"username\"]"));
		uname.sendKeys("student");
		
		WebElement pwd=driver.findElement(By.xpath("//input[@id=\"password\"]"));
		pwd.sendKeys("Password123");
		
		WebElement submit=driver.findElement(By.xpath("//button[@id=\"submit\"]"));
		submit.click();
		
		String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
		
		String currenturl=driver.getCurrentUrl();
		System.out.println(currenturl);
		
		if(currenturl.equals(expectedurl))
		{
			System.out.println("Login success");
		}
		
		else
		{
			System.out.println("Login failed");
		}
	}

}
