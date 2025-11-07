package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Response_codepgm 
{
	String url="https://www.google.com/";
	
	@Test
	public void linktest() throws Exception
	{
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		int responsecode=con.getResponseCode();
		System.out.println("Response code  : "+responsecode);
		
		
	}

	
	
	

}
