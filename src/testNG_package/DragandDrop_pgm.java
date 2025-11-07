package testNG_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDrop_pgm 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void drag() throws Exception
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000)); //implicit wait 
		
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement drop=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p/b"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(src, drop);
		act.perform();
		System.out.println("Drag and drop");
		
		WebElement doublec=driver.findElement(By.xpath("//div[@id=\"double-click\"]"));
		act.doubleClick(doublec).perform();
		
		WebElement first=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		act.moveToElement(first).perform();
		
		WebElement link1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a"));
		act.click(link1).perform();
		driver.switchTo().alert().accept();
	
		WebElement second=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		act.moveToElement(second).perform();
		
		WebElement link2=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/div/a"));
		act.click(link2).perform();
		driver.switchTo().alert().accept();
		
		WebElement third=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		act.moveToElement(third).perform();
		
		WebElement link3=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[1]"));
		act.click(link3).perform();
		driver.switchTo().alert().accept();
		
		WebElement link4=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/div/a[2]"));
		act.click(link4).perform();
		driver.switchTo().alert().accept();
		
		WebElement clickndhold=driver.findElement(By.xpath("//*[@id=\"click-box\"]"));
		act.clickAndHold(clickndhold).perform();
		
		
	}
		

}
