package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Text 
{

	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();  //maximise the browser window
		
		String src=driver.getPageSource();
		String expectedtest="Google";
		
		
		if(src.contains(expectedtest))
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
