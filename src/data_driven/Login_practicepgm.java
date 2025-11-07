package data_driven;

import java.io.File;
import java.io.FileInputStream;
import org.openqa.selenium.io.FileHandler;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login_practicepgm 
{
	
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void logincheck() throws Exception
	{
	
		//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		
		FileInputStream file=new FileInputStream("C:\\Users\\Thoshiba\\Desktop\\selenium works\\login2.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sh=wb.getSheet("login2");
		int rowcount=sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("UN : "+username);
			System.out.println("pwd : "+password);
			
			driver.navigate().refresh();
			
			driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
			Thread.sleep(2000);
			String expectedurl="https://www.saucedemo.com/inventory.html";
			
			String currenturl=driver.getCurrentUrl();
			System.out.println(currenturl);
			
			if(currenturl.equals(expectedurl))
			{
				
				System.out.println("Login success");
				System.out.println("Title is  : "+driver.getTitle());
				
				WebElement dropbtn=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
				dropbtn.click();
				Thread.sleep(2000);
				
				WebElement option=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[3]"));
				option.click();
				Thread.sleep(2000);
				
				WebElement addtocart=driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]"));
				addtocart.click();
				Thread.sleep(2000);
				
				WebElement cartclick=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
				cartclick.click();
				Thread.sleep(2000);
				
				WebElement checkoutbtn=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
				checkoutbtn.click();
	     		Thread.sleep(2000);
				
				WebElement fname=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
				fname.sendKeys("Sharan");
				
				WebElement lname=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
				lname.sendKeys("Das");
				
				WebElement zipcode=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
				zipcode.sendKeys("682509");
				
				WebElement continuebtn=driver.findElement(By.xpath("//*[@id=\"continue\"]"));
				continuebtn.click();
				
				WebElement finishbtn=driver.findElement(By.xpath("//*[@id=\"finish\"]"));
				finishbtn.click();
				Thread.sleep(2000);
				
			    File reg=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(reg,new File("C:\\Users\\Thoshiba\\Desktop\\selenium works\\screenshotwork\\screen.png"));
				System.out.println("Screen shot saved succesfully");
				
				WebElement backbtn=driver.findElement(By.xpath("//*[@id=\"back-to-products\"]"));
				backbtn.click();
				Thread.sleep(2000);
				
				WebElement menubtn=driver.findElement(By.xpath("//*[@id=\"react-burger-menu-btn\"]"));
				menubtn.click();
				
				Thread.sleep(1000);
				
				WebElement logout=driver.findElement(By.xpath("//*[@id=\"logout_sidebar_link\"]"));
				Actions act=new Actions(driver);
				act.moveToElement(logout).perform();
				Thread.sleep(1000);
				logout.click();

				
			}
			
			
			
			else
			{
				System.out.println("Login failed");
			}
			
			    wb.close();
		}
		
		        driver.close();
	}

}
