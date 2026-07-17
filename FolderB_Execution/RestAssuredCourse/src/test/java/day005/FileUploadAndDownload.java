package day005;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import org.testng.annotations.Test;


public class FileUploadAndDownload 
{
		//@Test(priority=1)	
		void singleFileUpload()
		{
			// Specify the path to the file you want to upload  // java.io.File
			File myFile = new File("C:\\Users\\hpk13\\Downloads\\All things on Selenium and Git and API\\API Testing\\API Automation RestAssured tool\\test.txt");
			
				
			given()
				.multiPart("file", myFile)           			 // "file" is the name of the parameter in the API request
				.contentType("multipart/form-data")  			// Set the content type to multipart/form-data
			.when()
				.post("http://localhost:8080/uploadFile")
			.then()
				.statusCode(200)
				.body("fileName", equalTo("test.txt"));
			    
		}
		@Test
		void multipleFilesUpload()
		{
			// Specify the path to the file you want to upload  // java.io.File
			File myFile1 = new File("C:\\Users\\hpk13\\Downloads\\All things on Selenium and Git and API\\API Testing\\API Automation RestAssured tool\\test1.txt");
			File myFile2 = new File("C:\\Users\\hpk13\\Downloads\\All things on Selenium and Git and API\\API Testing\\API Automation RestAssured tool\\test2.txt");
				
			given()
				.multiPart("file", myFile1)           			 // "file" is the name of the parameter in the API request
				.multiPart("file", myFile2) 
				.contentType("multipart/form-data")  			// Set the content type to multipart/form-data
			.when()
				.post("http://localhost:8080/uploadMultipleFiles")
			.then()
				.statusCode(200)
				.body("[0].fileName", equalTo("test1.txt"))
				.body("[1].fileName", equalTo("test2.txt"))
				.log().all();
			    
		}
		
		//@Test(priority=2)
		void fileDownload()
		{
			given()
				//.pathParam("fileName", "test.txt")
			.when()
				.get("http://localhost:8080/downloadFile/test.txt")
			.then()
				.statusCode(200)
				.log().all();
		}
		
		
		
		
		
}
