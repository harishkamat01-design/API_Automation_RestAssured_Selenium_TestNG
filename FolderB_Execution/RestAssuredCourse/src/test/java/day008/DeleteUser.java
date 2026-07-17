package day008;

import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;
public class DeleteUser 

{
	@Test
	void test_deleteUser(ITestContext context)
	{
		String bearerToken = "e058ea7c06d1757a7ddd34fc33f256ac6f3e6c261e576c51bb29520e126947b9";
	   	
		int id = (Integer) context.getSuite().getAttribute("user_id");
		//int id = (Integer) context.getAttribute("user_id"); // it comes from the getUser test
		   given()                                          //in the entire response body, we need only id
		 		 .headers("Authorization", "Bearer "+ bearerToken)
		 		 .pathParam("id", id)
		 		 
		 	.when()
		 		 .delete("https://gorest.co.in/public/v2/users/{id}")
		 		 
		 	.then()
		 		 .statusCode(204)
		 		 .log().all(); 		 
		 		 
	}

}
