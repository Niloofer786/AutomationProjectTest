package data_driven;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

                //IMPORTANT PROGRAM

public class Data_driven_pgm 
{
    ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\Thoshiba\\Desktop\\selenium works\\login.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);   //Excel workbook
		XSSFSheet sh=wb.getSheet("login");     //Excel sheet
		int rowcount=sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("UN : "+username);
			System.out.println("pwd : "+password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
			String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
			
			String currenturl=driver.getCurrentUrl();
			System.out.println(currenturl);
			
			if(currenturl.equals(expectedurl))
			{
				System.out.println("Login success");
			}
			
			else
			{
				System.out.println("Login failed");
			}
			
			wb.close();
		}
	}

}
