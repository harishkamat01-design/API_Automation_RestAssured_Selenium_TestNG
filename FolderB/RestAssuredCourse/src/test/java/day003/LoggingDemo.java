package day003;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class LoggingDemo 
{

	@Test
	void testLogs() 
	{
		given()
		.header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
		.when()
		       .get("https://reqres.in/api/users?page=2&id=8")
		
		.then()
		    // .log().body(); // log the response body
		    // .log().cookies(); // log the response cookies 
		    // .log().headers(); // log the response headers
		       .log().all();  // log everything about the response
	}
}
