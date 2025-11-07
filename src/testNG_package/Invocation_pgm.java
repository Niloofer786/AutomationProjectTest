package testNG_package;

import org.testng.annotations.Test;

public class Invocation_pgm
{
	@Test(priority = 2,invocationCount = 3) //method can call repeatedly
	public void abc()
	{
		System.out.println("The method is ABC");
	}
	
	@Test(priority = 3) //if priority is given to 2 methods and not given to 1 method,then the method which is not prioritized will execute first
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
