package Class2;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Iterator;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;


public class CookiesAndHeaders {

	
//	@Test(priority=1)
	void cookiesValidation()
	{
		
		
	Response res = given()
		
			.when()
			.get("https://www.google.com/");
	
	//get single cookie value
		
			//String CookieValue= res.getCookie("AEC");
			//System.out.println("The cookie value is     "+CookieValue);
		
	//get all cookies values
			
			Map<String,String> Cookies_Values=res.getCookies();
			//System.out.println(Cookies_Values.keySet());
			for (String k: Cookies_Values.keySet())
			
			{
				String Cookies_Values1=res.getCookie(k);
				System.out.println(k+"      "+Cookies_Values1);
				
			} 
			
	}
	
	
	@Test(priority=2)
	void headresValidation()
	{
		
		
	Response res = given()
		
			.when()
			.get("https://www.google.com/");
	
	//get single cookie value
		
		//	String HeaderValue= res.getHeader("Content-Type");
		//	System.out.println("The header value is     "+HeaderValue);
		
	//get all Header values
			
		/*	Headers HeaderValue1=res.getHeaders();
	
			for(Header hd:HeaderValue1)
			
			{
				System.out.println(hd.getName()+"      "+hd.getValue());
				
			} */
	}
	
}
