package day006;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationDeserialization 
{
	 // POJO → JSON (Serialization)
   // @Test(priority=1)
    public static void convertPojo2Json() throws JsonProcessingException 
    {
        // Create Java object using POJO class
        POJOStudent stupojo = new POJOStudent();
        stupojo.setName("Scott");
        stupojo.setLocation("France");
        stupojo.setPhone("123456");
        String coursesArr[] = {"C", "C++"};
        stupojo.setCourses(coursesArr);

        // Convert Java object → JSON object (Serialization)
        ObjectMapper objMapper = new ObjectMapper();
        String jsondata = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(stupojo);

        System.out.println("Serialized JSON:\n" + jsondata);
    }
    


    // JSON → POJO (De-serialization)
     @Test(priority=2)
    public static void convertJson2Pojo() throws JsonProcessingException 
    {
        String jsondata = "{\r\n"
                + " \"name\" : \"Scott\",\r\n"
                + " \"location\" : \"France\",\r\n"
                + " \"phone\" : \"123456\",\r\n"
                + " \"courses\" : [ \"C\", \"C++\" ]\r\n"
                + "}";

        // Convert JSON data → POJO object
        ObjectMapper objMapper = new ObjectMapper();
        POJOStudent stupojo = objMapper.readValue(jsondata, POJOStudent.class);

        // Print POJO data
        System.out.println("\nDeserialized POJO Data:");
        System.out.println("Name: " + stupojo.getName());
        System.out.println("Location: " + stupojo.getLocation());
        System.out.println("Phone: " + stupojo.getPhone());
        System.out.println("Course 1: " + stupojo.getCourses()[0]);
        System.out.println("Course 2: " + stupojo.getCourses()[1]);
    }

    public static void main(String[] args) throws JsonProcessingException 
    {
        convertPojo2Json();
        convertJson2Pojo();
    }
}



/* TEST 1 - OUTPUT: POJO → JSON (Serialization)
Serialized JSON: 
{
  "name" : "Scott",
  "location" : "France",
  "phone" : "123456",
  "courses" : [ "C", "C++" ]
}
PASSED: day006.SerializationDeserialization.convertPojo2Json
*/
    
/* TEST 2 - OUTPUT: JSON → POJO (De-serialization)
     Deserialized POJO Data:
Name: Scott
Location: France
Phone: 123456
Course 1: C
Course 2: C++
PASSED: day006.SerializationDeserialization.convertJson2Pojo

===============================================
    Default test
    Tests run: 1, Failures: 0, Skips: 0
===============================================


===============================================
Default suite
Total tests run: 1, Passes: 1, Failures: 0, Skips: 0
===============================================
     */

