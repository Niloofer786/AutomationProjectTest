package testNG_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionclass_pgm
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu");
		driver.manage().window().maximize();
	}
	
	@Test
	public void click() throws Exception
	{
		WebElement right=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act=new Actions(driver);  //act is an object of action class,new Actions(driver) -->connects action class with the current browser
		act.contextClick(right);
		act.perform();
		System.out.println("Right clicked");
		
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
		edit.click();
		
		Alert a=driver.switchTo().alert();
		Thread.sleep(2000);
		a.accept();
		
		WebElement doubleclick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		
		act.doubleClick(doubleclick);
		act.perform();
		
		Thread.sleep(3000);
	    a=driver.switchTo().alert();
		a.accept();
		
		
		
	}

}
