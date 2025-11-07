package junitpackage;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_Count 
{
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		 List<WebElement> li=driver.findElements(By.tagName("a"));  //Findelements used to locate multiple elements
		 int linkcount=li.size();
		 System.out.println("No.of links available :"+linkcount);
		 
		 if(linkcount==30)
		 {
			 System.out.println("Link count matches");
		 }
		 else
		 {
			 System.out.println("count not matches");
		 }
		 
		 for(WebElement v:li)
		 {
			 
			String link= v.getDomAttribute("href"); //<a href="www.facebook.com">
			String linktext=v.getText(); //retrieves text
			
			System.out.println(link+"  ----   "+linktext);
		 }
	}

}
