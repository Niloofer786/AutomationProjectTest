package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_pgm 
{
	ChromeDriver driver;
	@Before
	public void setuppage()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Thoshiba/Desktop/selenium%20works/alertfile.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws Exception
	{
		WebElement alertbutton=driver.findElement(By.xpath("//input[@value=\"Display alert box\"]"));
		alertbutton.click();
		Thread.sleep(5000);
		
		Alert a =driver.switchTo().alert();
		a.accept();
		
		
		WebElement first_name=driver.findElement(By.xpath("//input[@name=\"firstname\"]"));
		first_name.sendKeys("Niloofer");
		
		WebElement last_name=driver.findElement(By.xpath("//input[@name=\"lastname\"]"));
		last_name.sendKeys("V M");
		
		WebElement submit=driver.findElement(By.xpath("//input[@value=\"submit\"]"));
		submit.click();
	}

}



