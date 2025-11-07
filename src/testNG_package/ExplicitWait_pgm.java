package testNG_package;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExplicitWait_pgm 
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
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));  //Explicit wait
		
		WebElement electronics=driver.findElement(By.linkText("Electronics"));
		Actions act=new Actions(driver);
		act.moveToElement(electronics).perform();
		
		System.out.println("clicked");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
		
		System.out.println("CLicked");
	}

}


