package testNG_package;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_pgm2 
{
	@BeforeTest(alwaysRun = true) //if alwaysRun=true is not mentioned,it will not execute in grouping
	public  void display()
	{
		System.out.println("Before test annotation");
		
	}
	
	@Test(priority = 4,groups = "sanity")
	public void test1()
	{
		System.out.println("Test1 annotation");
	}
	
	@Test(priority = 3,groups = "sanity")
	public void test2()
	{
		System.out.println("Test2 annotation");
	}
	
	@Test(priority = 2,groups = "smoke")
	public void test3()
	{
		System.out.println("Test3 annotation");
	}
	
	@Test(priority = 1,groups = "smoke")
	public void test4()
	{
		System.out.println("Test4 annotation");
	}
	
	@Test(priority = 5,groups = {"Regression","sanity"})
	public void test5()
	{
		System.out.println("Test5 annotation");
	}
	
	
	@AfterTest(alwaysRun = true)
	public void teardown()
	{
		System.out.println("After method is displayed");
	}


}
