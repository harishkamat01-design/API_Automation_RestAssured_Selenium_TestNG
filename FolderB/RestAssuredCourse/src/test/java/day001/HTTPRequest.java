package day001;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

/*
given()           -           content type, set cookies, add auth, add param, set headers info etc....

when()            -           get, post, put, delete

then()            -           validate status code, extract response, extract headers cookies & response body....
*/


public class HTTPRequest 
{
	
	int id;
	
	@Test(priority=1)
	void getUser()
	{		
		 given()
		     .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
		.when()
		     .get("https://reqres.in/api/users?page=2")
		     
		.then()
		     .statusCode(200)
		     .body("page", equalTo(2))
		     .log().all(); // entire response will be printed in console
	}
	
	@Test(priority=2)
	void createUser()
	{
	    HashMap data = new HashMap();    //HashMap stores key–value pairs for the JSON body.
	    data.put("name", "pavan");
	    data.put("job", "trainer");

	    id=given()
	        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .post("https://reqres.in/api/users")
	        .jsonPath().getInt("id");
	        
	        //.then()
	        //.statusCode(201)
	        //.log().all();
	}


	@Test(priority=3,dependsOnMethods= {"createUser"})
	void updateUser()
	{
	    HashMap data = new HashMap();
	    data.put("name", "harish");
	    data.put("job", "Giver");

	    given()
	        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .put("https://reqres.in/api/users/"+id)
	  
	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority=4)
	void deleteUser()
	{
	    given()
	    		.header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	    .when()
	    		.delete("https://reqres.in/api/users/"+id)
	    .then()
	    		.statusCode(204)
	    		.log().all();
	}
		
}
