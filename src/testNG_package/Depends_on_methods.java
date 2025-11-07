package testNG_package;

import org.testng.annotations.Test;

public class Depends_on_methods
{
	@Test
	public void reg()
	{
		System.out.println("REGISTRATION method");
	}
	
	@Test(dependsOnMethods = "reg")
	public void log()
	{
		System.out.println("Login page");
	}

	@Test(dependsOnMethods = {"reg","log"})
	public void home()
	{
		System.out.println("HOME page");
	}
}
