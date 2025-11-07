package junitpackage;

//import java.sql.Time;

//import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_containspgm 
{
	ChromeDriver driver;
	//int sleep;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void register()
	{
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		mail.sendKeys("abc");
		
		WebElement home=driver.findElement(By.xpath("//a[contains(text(),'Rediff Home')]"));
		home.click();
		
	}
	
	//@After
//	public void terdown()
//	{
	//	
		//Time.sleep(1);
	//	driver.close();
//	}

}
