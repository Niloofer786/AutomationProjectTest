package testNG_package;

import org.testng.annotations.Test;

public class Priority_pgm 
{
	@Test
	public void abc()
	{
		System.out.println("The method is ABC");
	}
	
	@Test
	public void xyz()
	{
		System.out.println("The method is XYZ");
	}
	
	@Test
	public void pqr()
	{
		System.out.println("The method is PQR"); //if not prioritized,pgm execution will be in alphabetical order of method name
	}


}
