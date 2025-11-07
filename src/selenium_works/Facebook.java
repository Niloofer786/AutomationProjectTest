package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook 
{

	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		String actual=driver.getTitle();
		System.out.println(actual);
		
		String expectedT="Facebook – log in or sign up";
		
		if(actual.equals(expectedT))  // also can use equalsignore case
		{
			System.out.println("Titile is same");
			
		}
		
		else
		{
			System.out.println("Title is different");
		}
		
		
		String src=driver.getPageSource();
		String expectedword="Facebook";
		
		if(src.contains(expectedword))
		{
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("Text is not present");
		}
		
		driver.close();

	}

}
