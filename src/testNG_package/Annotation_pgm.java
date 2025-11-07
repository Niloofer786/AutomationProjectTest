package testNG_package;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation_pgm 
{
	@BeforeTest
	public void beforetestmethod()
	{
		System.out.println("@Before Test annotaion method");
	}
	
	@BeforeMethod
	public void display()
	{
		System.out.println("@BeforeMethod annotation is used");
	}
	
	@Test 
	public void test1()
	{
		System.out.println("Test1 annotation");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test2 annotaton");
	}
	
	@Test
	public void test3()
	{
		System.out.println("Test3 annottation");
	}
	
	@AfterMethod
	public void display2()
	{
		System.out.println("After method");
	}
	
	@AfterTest
	public void teardown()
	{
		System.out.println("After test annotation");
	}

}
