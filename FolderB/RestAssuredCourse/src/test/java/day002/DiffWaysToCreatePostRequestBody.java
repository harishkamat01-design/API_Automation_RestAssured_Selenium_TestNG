package day002;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

/*
 How many ways we create request body
------------------	
1) HashMap
2) using org.json
3) using POJO (Plain Old Java Object)
4) using external JSON file
 */

public class DiffWaysToCreatePostRequestBody 
{

	// 1) Post Request Body using HashMap
	
	//@Test(priority=1)
	void testpostUsingHashMap() {
	    HashMap<String, Object> data = new HashMap<>();
	    data.put("name", "Scoot");
	    data.put("location", "France");
	    data.put("phone", "1234567891");
	    String courseArr[] = {"C","C++"};
	    data.put("courses", courseArr);

	   String id = given()
	        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .extract()
	        .path("id"); // capture generated ID

	    System.setProperty("studentId", String.valueOf(id));
	}
	



	// 2) Post Request Body using JSONLibrary
	//@Test(priority=1)
	void testpostUsingJsonLibrary() {
	    JSONObject data = new JSONObject();
	    data.put("name", "Scoot");
	    data.put("location", "France");
	    data.put("phone", "1234567891");
	    String courseArr[] = {"C","C++"};
	  
	   String id = given()
	        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	        .contentType("application/json")
	        .body(data.toString())    // json to string
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .extract()
	        .path("id"); // capture generated ID

	    System.setProperty("studentId", String.valueOf(id));
	}
	
	
	// 3) Post Request Body using POJO CLass
		//@Test(priority=1)
		void testpostUsingPOJOClass() {
			POJO_PostRequest data = new POJO_PostRequest();  // create object of POJO class
		   data.setName("Scoot");
		   data.setLocation("France");
		   data.setPhone("1234567891");		
		   String courseArr[] =  {"C","C++"};
		   data.setCourses(courseArr);
		    
		    
		  
		   String id = given()
		        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
		        .contentType("application/json")
		        .body(data)    // POJO class object
		    .when()
		        .post("http://localhost:3000/students")
		    .then()
		        .statusCode(201)
		        .extract()
		        .path("id"); // capture generated ID

		    System.setProperty("studentId", String.valueOf(id));
		}
		
		//4) Post Request Body using  External JSON file 
		@Test(priority=1)
		void testpostUsingExternalJsonFile() throws FileNotFoundException 
		{
			
		    File f = new File(".\\body.json");   // location of external json file
		    FileReader fr = new FileReader(f);   // read file
		    
		    JSONTokener jt = new JSONTokener(fr);  // convert file to json
		    JSONObject data = new JSONObject(jt);  // convert json to json object
		  
		    
		  
		   String id = given()
		        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
		        .contentType("application/json")
		        .body(data.toString())    // json to string
		    .when()
		        .post("http://localhost:3000/students")
		    .then()
		        .statusCode(201)
		        .extract()
		        .path("id"); // capture generated ID

		    System.setProperty("studentId", String.valueOf(id));
		}
	
	@Test(priority=2)
	void testDelete() {
	    String id = System.getProperty("studentId");

	    given()
	        .header("x-api-key", "free_user_3FwGA5diBqj2akrr2Q7tQVd0QUr")
	        .contentType("application/json")
	    .when()
	        .delete("http://localhost:3000/students/" + id)
	    .then()
	        .statusCode(anyOf(is(200), is(204)));
	}
	
}
