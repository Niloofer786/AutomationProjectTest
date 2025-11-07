package testNG_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ImplicitWait_pgm 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void mouse() throws Exception
	{
		
		//WebElement electronics=driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]")); :sometimes Xpath was not getting correctly.so use by.linktext
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //waits 20milliseccond for each line of code
		WebElement electronics=driver.findElement(By.linkText("Electronics"));
		Actions act=new Actions(driver);
		act.moveToElement(electronics).perform();
		
		System.out.println("clicked");
		
		WebElement link=driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")); //element not interactable exception :when page is not loaded properly
		//in this program current link can't clicked ,later xpath changed
		link.click();
	}

}
