package testNG_package;

import org.testng.annotations.Test;

public class Enabled_pgm
{
	@Test(priority = 2,enabled = false) //method is disabled
	public void abc()
	{
		System.out.println("The method is ABC");
	}
	
	@Test(priority = 3) 
	public void xyz()
	{
		System.out.println("The method is XYZ");
	}
	
	@Test(priority = 1)
	public void pqr()
	{
		System.out.println("The method is PQR");
	}

}
