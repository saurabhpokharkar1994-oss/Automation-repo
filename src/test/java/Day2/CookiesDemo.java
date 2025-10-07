package Day2;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;


public class CookiesDemo {
	
	@Test(priority=1)
	void testCookies()
	{

		 given()
		
		
		.when()
		      .get("https://www.google.com")
		  
		 .then()
		      .cookie("")
		      .log().all();
	}
	
	@Test(priority=2)
	void getcookiesInfo()
	{

		Response res=given()
		
		.when()
		     .get("https://www.google.com");
		 
		//For single cookie info
		String  cookie_value=res.getCookie("");
		System.out.println("value of cookie is====>"+cookie_value);
		
		//for all cookie info
		Map<String,String> cookies_values=res.getCookies();
		
		//System.out.println(cookies_values.keySet());
		
		for(String k:cookies_values.keySet())
		{
			String cookie_value1=res.getCookie(k);
			System.out.println(k+"      "+cookie_value1);
		}
		
		

}
}

