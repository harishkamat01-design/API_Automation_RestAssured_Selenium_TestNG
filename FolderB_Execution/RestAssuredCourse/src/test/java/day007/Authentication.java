package day007;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class Authentication 
{
	@Test(priority = 1)
	void testbasicAuth() 
	{
		//data creation will be provided before the .given() method
		
		
		 given() // Pre-Requisites
		 		.auth().basic("postman", "password")     // un and pswd from postman itself
		 
		.when() //Action or request body by the user
		 .get("https://postman-echo.com/basic-auth")   
		 
		 
		.then() // Assertion and validation of the response body
		 	.statusCode(200)
		 	.body("authenticated", equalTo(true))                          
		 	.log().all();
		
		System.out.println("Basic Authentication");
	}

	
	@Test(priority = 2)
	void testDigestAuth() 
	{
		//data creation will be provided before the .given() method
		
		
		 given() // Pre-Requisites
		 		.auth().digest("postman", "password")     // un and pswd from postman itself
		 
		.when() //Action or request body by the user
		 .get("https://postman-echo.com/basic-auth")   
		 
		 
		.then() // Assertion and validation of the response body
		 	.statusCode(200)
		 	.body("authenticated", equalTo(true))                          
		 	.log().all();
		
		System.out.println("Basic Authentication");
	}
	
	@Test(priority = 3)
	void testPreemptiveAuth() 
	{
		//data creation will be provided before the .given() method
		
		
		 given() // Pre-Requisites
		 		.auth().preemptive().basic("postman", "password")     // un and pswd from postman itself
		 
		.when() //Action or request body by the user
		 .get("https://postman-echo.com/basic-auth")   
		 
		 
		.then() // Assertion and validation of the response body
		 	.statusCode(200)
		 	.body("authenticated", equalTo(true))                          
		 	.log().all();
		
		System.out.println("Basic Authentication");
	}
	
	@Test(priority = 4)
	void testbearerTokenAuth() 
	{
		
		
		String BearerToken = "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";	

		 given() 
		 		 .headers("Authorization", "Bearer "+ BearerToken)
		 
		.when() 
		 .get("https://api.github.com/user/repos")		   //all the repos of github , create a access token 
		 
		 .then() 
		 .statusCode(200)
		.log().all();
	}
	
	//@Test(priority = 5)	
	void testOAuth1Authentication()
	{
		given()
		.auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")	 // SYNTAX of OAuth1.0
		
		.when()
		     .get("url")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority = 6)	
		void testOAuth2Authentication()
		{
			given()
			.auth().oauth2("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")	 // SYNTAX of OAuth2.0
			
			.when()
			     .get("https://api.github.com/user/repos")
			.then()
				.statusCode(200)
				.log().all();
		}
	
	
	//@Test(priority = 7)
	void testAPIKetAuthentication()
	{
		given()
		.queryParam("appid","PROVIDE THE API KEY Here")	 // SYNTAX of API KEY
		
		.when()
		     .get("PROVIDE THE URL")
		.then()
			.statusCode(200)
			.log().all();
	}	
}

/* OUTPUT 1 and 2 and 3 (as all are same):
{
    "authenticated": true
}
Basic Authentication
PASSED: day007.Authentication.testPreemptiveAuth
PASSED: day007.Authentication.testbasicAuth
PASSED: day007.Authentication.testDigestAuth
===============================================
Default test
Tests run: 3, Failures: 0, Skips: 0
===============================================
Default suite
Total tests run: 3, Passes: 3, Failures: 0, Skips: 0
===============================================

*/