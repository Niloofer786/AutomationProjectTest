package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo
{

	public static void main(String[] args)
	{
		
		ChromeDriver driver=new ChromeDriver(); 
		driver.get("https://www.google.com/"); //to open browser
		
		//driver.close();  //automatically closes the current browser window.if multiple tabs are open
		                    //only currect tab is closed
		
		//driver.quit(); //same action will perform as close.dif is it closes all browser tabs opened by
		               // webdriver and also ends the web driver session completely
		
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		String expectedTitle="google";
		
		if(actualTitle.equals(expectedTitle))  // also can use equalsignore case
		{
			System.out.println("Titile is same");
			
		}
		
		else
		{
			System.out.println("Title is different");
		}
	}

}
