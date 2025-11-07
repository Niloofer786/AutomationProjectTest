package testNG_package;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker_pgm 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	@Test
	public void datep() throws Exception
	{
		WebElement datepick=driver.findElement(By.xpath("//input[@id=\"datepicker1\"]"));
		datepick.click();
		Thread.sleep(1000);
		
		WebElement datesend=driver.findElement(By.xpath("//input[@id=\"datepicker2\"]"));
		datesend.sendKeys("12/12/25");
		Thread.sleep(2000);
		
		datepicker("October 2026","22");
		
	}
	private void datepicker(String expmonth, String expdate) throws Exception 
	{
		while(true)  //find month
		{
			
		   WebElement txt=driver.findElement(By.xpath("//*[@id=\'ui-datepicker-div\']/div/div"));
		   String month=txt.getText();
		   System.out.println(month);
		
			if(expmonth.equals(month))
			{
				break;
			}
			else
			{
				WebElement arrow=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span"));
				arrow.click();
			}
		}
		
		/*
		 * Thread.sleep(2000); driver.findElement(By.xpath(
		 * "//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[5]/td[5]/a")).click();
		 */
		
		//select date
		List<WebElement> date=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
															
		for(WebElement d:date)
		{
			String datetext=d.getText();
			if(datetext.equals(expdate))
			{
				d.click();
				System.out.println("DAte selected");
				break;
			}
		}
		
	}

}
