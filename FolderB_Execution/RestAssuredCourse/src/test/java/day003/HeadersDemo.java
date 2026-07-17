package day003;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;


public class HeadersDemo 

{
	
	//@Test(priority=1)
	void testHeaders() 
	{
		given()
		
		.when()
		       .get("https://www.google.com")
		
		.then()
		      .header("Content-Type","text/html; charset=ISO-8859-1")
		      .and()
		      .header("Content-Encoding","gzip")
		      .and()
		      .header("Server","gws")
		      .and()
		      .header("X-XSS-Protection","0")
		      .header("X-Frame-Options","SAMEORIGIN")
		      
		      
		      .log().all();
	}

	
	@Test(priority=1)
	void getHeaders() 
	{
		Response res=given()  // capture entire response in res variable
				    .when()
				          .get("https://www.google.com");
		
		//Get single header info using java program
		//String header_value=  res.getHeader("Content-Type");	 
		//System.out.println("Content-Type Header Value is: "+header_value);          //Content-Type Header Value is: text/html; charset=ISO-8859-1
		
		      
		//Get all headers info using java program
		 Headers myHeaders =res.getHeaders();
		
		for(Header hd:myHeaders)
		
			{
				    System.out.println("Header Name is: "+hd.getName()+" Header Value is: "+hd.getValue());
			}
	}

	
	
	
	
}
