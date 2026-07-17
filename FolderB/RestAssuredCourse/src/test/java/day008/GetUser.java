package day008;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class GetUser 
{
	@Test
	void test_getUser(ITestContext context)
	{
		int id = (Integer) context.getSuite().getAttribute("user_id"); // it comes from the getUser test
		//int id = (Integer) context.getAttribute("user_id"); // it comes from the getUser test
		String bearerToken = "e058ea7c06d1757a7ddd34fc33f256ac6f3e6c261e576c51bb29520e126947b9";
		 
		given()
			.headers("Authorization", "Bearer "+ bearerToken)
			.pathParam("id", id)
		.when()
		.get("https://gorest.co.in/public/v2/users/{id}")
		
		.then()
		.statusCode(200)
		.log().all()
		;
		
	}

}
