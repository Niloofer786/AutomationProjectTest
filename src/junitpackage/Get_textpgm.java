package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_textpgm
{
	
	ChromeDriver driver;
	@Before
	public void setuppage()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void displaytext()
	{
		WebElement heading=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/h2"));
		//heading.getText();
		System.out.println(heading.getText());
		
		//WebElement link=driver.findElement(By.xpath("//*[@id=\"u_0_6_k1\"]"));
		
	}

}
