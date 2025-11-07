package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_pgm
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
	public void dropdownmethod()
	{
		
		WebElement day=driver.findElement(By.xpath("//select[@class=\"day\"]"));
		Select obj=new Select(day);
		//obj.selectByIndex(4);
		//obj.selectByValue("05");
		obj.selectByVisibleText("21");
		
		WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
		Select objmaonth=new Select(month);
		objmaonth.selectByIndex(5);
		
		WebElement year=driver.findElement(By.xpath("//select[@class='year']"));
		Select objyear=new Select(year);
		objyear.selectByValue("2002");
		
		String expected="Check availability";
		WebElement check=driver.findElement(By.xpath("//input[@class='btn_checkavail button']"));
		//System.out.println(check.getText());
		String actualtext=check.getDomAttribute("value");
		System.out.println(actualtext);
		if(expected.equals(actualtext))
		{
			System.out.println("Matching");
		}
		else
		{
			System.out.println("Not mtching");
		}
		
	}
	
	

}
