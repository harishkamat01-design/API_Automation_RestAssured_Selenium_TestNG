package day008;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdateUser 
{
	@Test
	void test_updateUser(ITestContext context)
	
	{
		 Faker faker = new Faker();
		   
		   JSONObject data = new JSONObject();
		   data.put("name", faker.name().fullName());
		   data.put("gender", "Male");
		   data.put("email", faker.internet().safeEmailAddress());
		   data.put("status", "active");
		   
		   String bearerToken = "e058ea7c06d1757a7ddd34fc33f256ac6f3e6c261e576c51bb29520e126947b9";
		   	
		   int id = (Integer) context.getSuite().getAttribute("user_id");
		   //int id = (Integer) context().getAttribute("user_id"); // it comes from the getUser test
	       given()                                          //in the entire response body, we need only id
		 		 .headers("Authorization", "Bearer "+ bearerToken)
		 		 .contentType("application/json")
		 		 .body(data.toString())
		 		 .pathParam("id", id)
		     .when()
		   		.put("https://gorest.co.in/public/v2/users/{id}")
		         
		   		.then()
		   		.statusCode(200)
		   		.log().all();
		    
		
	}

}
