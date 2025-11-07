package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode_fb_pgm 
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
			
			//System.out.println(link+"  ----   "+linktext);
			verify(link);
		 }
	}

	private void verify(String link) 
	{
		try
		{
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			if(con.getResponseCode()==200)
			{
				System.out.println("Success response code is 200 : "+link);
			}
			
			else if(con.getResponseCode()==404)
			{
				System.out.println("Broken link response code is 404 :  "+link);
			}
		}
		
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}


}
