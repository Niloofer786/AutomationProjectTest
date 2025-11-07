package junitpackage;

//import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Kerala_pro2 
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
		
		//driver.findElement(By.id("ulogin")).sendKeys("Manuu");
		
		WebElement uname=driver.findElement(By.id("ulogin"));
		uname.sendKeys("SAmmm");
		
		WebElement password=driver.findElement(By.id("upass"));
		password.sendKeys("Newpass");
		//driver.findElement(By.id("upass")).sendKeys("Manuu");
		
		//driver.findElement(By.id("sub_logbtn")).click();
		
		WebElement loginbutton=driver.findElement(By.id("sub_logbtn"));
		loginbutton.click();
		System.out.println("Login succesful");
	}
	/*
	 * @After public void teardown() { driver.quit(); }
	 */

}
