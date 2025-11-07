package testNG_package;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params_pgm 
{
	
	@Parameters("a")
	@Test
	public void display(String a)
	{
		System.out.println("Value is  : "+a);
	}

}
