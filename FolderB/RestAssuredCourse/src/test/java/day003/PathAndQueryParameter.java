package day003;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PathAndQueryParameter 
{
	@Test		
	void testQueryAndPathParameter() 
	{
		
		
		given()
				.pathParam("myPath", "users") // path parameter
				.queryParam("page", 2)        //query parameter
				.queryParam("id",5)           //query parameter
				.header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
		.when()
				.get("https://reqres.in/api/{myPath}") // path parameter
		.then()
				.statusCode(200)
				.log().all();
			
	}
}
