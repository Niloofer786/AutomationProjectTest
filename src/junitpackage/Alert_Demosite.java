package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Demosite
{
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws Exception
	{
		WebElement alertwithok=driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]"));
		alertwithok.click();
		Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert();
		a.accept();
		
		WebElement secondalert=driver.findElement(By.xpath("//a[@href=\"#CancelTab\"]"));
		secondalert.click();
		Thread.sleep(2000);
		
		WebElement navsecond=driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]"));
		navsecond.click();
		Thread.sleep(2000);
		
		a=driver.switchTo().alert();
		a.dismiss();
		Thread.sleep(2000);
		
		WebElement thirdalert=driver.findElement(By.xpath("//a[@href=\"#Textbox\"]"));
		thirdalert.click();
		Thread.sleep(1000);
		
		WebElement navthird=driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]"));
		navthird.click();
		Thread.sleep(2000);
		
		a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		
		
	}

}
