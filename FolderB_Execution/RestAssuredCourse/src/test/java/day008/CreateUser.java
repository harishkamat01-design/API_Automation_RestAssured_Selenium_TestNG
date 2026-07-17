package day008;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class CreateUser 
{
	@Test
   void test_createUser(ITestContext context)
   {
	   //creation of the data is important here
	   Faker faker = new Faker();
	   
	   JSONObject data = new JSONObject();
	   data.put("name", faker.name().fullName());
	   data.put("gender", "Male");
	   data.put("email", faker.internet().safeEmailAddress());
	   data.put("status", "inactive");
	   
	   String bearerToken = "e058ea7c06d1757a7ddd34fc33f256ac6f3e6c261e576c51bb29520e126947b9";
	   		
      int id =given()                                          //in the entire response body, we need only id
	 		 .headers("Authorization", "Bearer "+ bearerToken)
	 		 .contentType("application/json")
	 		 .body(data.toString())
	     .when()
	   		.post("https://gorest.co.in/public/v2/users")
	         .jsonPath().getInt("id");                     
	   System.out.println("IdGenerated is:" +id);             //output --> IdGenerated is:8542010
	   
	   
	   //context.setAttribute("user_id", id);                  // CREATE -  similar to variable like environment,collection in Postman
	   context.getSuite().setAttribute("user_id", id);  
   }
   
}
