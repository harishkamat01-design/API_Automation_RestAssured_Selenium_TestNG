package day004;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParsingJSONResponseData 

{
	@Test
	void testJSONResponse()
	{
		//Approach 1
		
		/*given()
		      .contentType(ContentType.JSON)   
		     
		.when()
		     .get("http://localhost:3000/store")
		     
		.then()
		    .statusCode(200)
		    .header("Content-Type", "application/json")
			.body("book[3].title",equalTo("The Lord of the Rings"));   */

		//Approach 2
		
		Response res= given()                                 //res holds the response of the request
		                   .contentType(ContentType.JSON)     
		              .when()
		      	           .get("http://localhost:3000/store");
		
		//testNG assertions
	
		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.header("Content-Type"), "application/json");
		
		Assert.assertEquals(res.jsonPath().getString("book[3].title"), "The Lord of the Rings");
		Assert.assertEquals(res.getHeader("Content-Type"), "application/json");
		
		//JSONOBJECT Class approach
		JSONObject jo = new JSONObject(res.asString()); //convert response to JSON object type
		
		
		 //search for title of the book in json - validation 1
		 boolean status = false;

		 for (int i = 0; i < jo.getJSONArray("book").length(); i++) {
		     String bookTitle = jo.getJSONArray("book").getJSONObject(i).get("title").toString();

		     if (bookTitle.equals("The Lord of the Rings")) {
		         status = true;
		         break;
		     }
		 }

		 Assert.assertEquals(status, true);

		 //validate total price of books
		 double totalprice = 0;
		 for (int i = 0; i < jo.getJSONArray("book").length(); i++) 
		 {
		     String price = jo.getJSONArray("book").getJSONObject(i).get("price").toString();
		     totalprice = totalprice+Double.parseDouble(price);  
		 }

		System.out.println("Total price of books is: " + totalprice);  //526.0
		Assert.assertEquals(totalprice, 526.0);
	}
}		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

