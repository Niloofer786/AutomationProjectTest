package testNG_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Autoit_fileupload 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	
	@SuppressWarnings("deprecation")
	@Test
	public void btnclick() throws Exception
	{
		WebElement btn=driver.findElement(By.xpath("//a[@id=\"pickfiles\"]"));
		btn.click();
		
		Runtime.getRuntime().exec("C:\\Users\\Thoshiba\\Desktop\\'selenium works'\\autoit\\fileuploadautoit.exe");
		Thread.sleep(2000);
		System.out.println("Uploaded");
	}

}
