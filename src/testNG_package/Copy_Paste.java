package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_Paste
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement fname=driver.findElement(By.xpath("//input[@placeholder=\"Enter your full name\"]"));
		fname.sendKeys("Sameera");
		
		Actions act= new Actions(driver);
		
		act.keyDown(fname,Keys.CONTROL).sendKeys("a");  //press control key		
		act.keyUp(Keys.CONTROL);  //release the control key
		act.keyDown(fname,Keys.CONTROL).sendKeys("c");
		act.keyUp(Keys.CONTROL);
				
		WebElement mailid=driver.findElement(By.xpath("//input[@placeholder=\"Enter Rediffmail ID\"]"));
		act.keyDown(mailid,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();
		
		
		System.out.println("Copy pasted successfully");
	}

}
