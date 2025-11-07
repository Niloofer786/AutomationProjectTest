package junitpackage;

//import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_pgm 
{
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5km84u9k2k_e&adgrpid=155259813113&hvpone=&hvptwo=&hvadid=774088017331&hvpos=&hvnetw=g&hvrand=6781581446314916017&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149272&hvtargid=kwd-304880464215&hydadcr=14450_2429122&gad_source=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void searching()
	{
		WebElement search=driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		search.sendKeys("mobiles");
		
		WebElement searchbutton=driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]"));
		searchbutton.sendKeys("mobiles",Keys.ENTER);
		//searchbutton.click();
		
		WebElement clicklink=driver.findElement(By.xpath("//button[@id=\"a-autoid-3-announce\"]"));
		clicklink.click();
		
		System.out.println("hello");
		//WebElement product=driver.findElement(By.xpath("//a[Contains(text(),'Samsung-MediaTek-Dimensity-Charging-Upgrades')]"));
		//String l =product.getDomAttribute("href");
		//System.out.println(l);
		//product.click();                                 
		//System.out.println("Clicked");
		
		WebElement cart=driver.findElement(By.xpath("//a[@id=\"nav-cart\"]"));
		cart.click();
		
		WebElement signin=driver.findElement(By.id("a-autoid-0-announce"));
		signin.click();
		
		//driver.navigate().back();
		
		
	}
	

}
