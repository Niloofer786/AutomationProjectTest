package testNG_package;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


							// VERY IMPORTANT PROGRAM
public class Window_Handlerpgm
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception
	{
		String parentwindow=driver.getWindowHandle(); //details of parent window
		System.out.println("Title of googgle"+driver.getTitle());
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println("Title of facebook"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com/");
		System.out.println("Title of flipcart"+driver.getTitle());
		
		ArrayList<String>windowdetails=new ArrayList<String>(driver.getWindowHandles()); //to store all open browser ,store in a list so that it can arrange in order
		driver.switchTo().window(windowdetails.get(1));
		System.out.println("First tab title is"+driver.getTitle());
		Thread.sleep(3000);
		
		driver.switchTo().window(parentwindow);
		driver.switchTo().newWindow(WindowType.WINDOW);  //opens a new window
	}

}
