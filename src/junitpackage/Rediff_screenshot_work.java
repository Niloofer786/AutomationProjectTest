package junitpackage;

import java.io.File;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Rediff_screenshot_work
{
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screen() throws Exception
	{
		File reg=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(reg,new File("./screenshot/Registrationpage.png"));
		
		WebElement radio=driver.findElement(By.xpath("//input[@value=\"f\"]"));
		radio.click();
		
		if(radio.isEnabled())
		{
			System.out.println("Radio button for FEMALE is selected");
		}
		else
		{
			System.out.println("Not selected");
		}
	}

}
