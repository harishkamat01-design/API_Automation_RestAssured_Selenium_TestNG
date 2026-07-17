package day006;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

public class JSONSchemaValidation 
{
	@Test
	void validateJSONSchema()
	{
		// This method will be used to validate JSON schema
		given()
		
		.when()
			.get("http://localhost:3000/definitions")
		.then()
		      //Schema file should be in the resources folder of the project
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("storeJSONSchema.json"))
			.log().all();
		
	}
}


/*  
 * OUTPUT
HTTP/1.1 200 OK
X-Powered-By: tinyhttp
Access-Control-Allow-Origin: *
Access-Control-Allow-Methods: GET, HEAD, PUT, PATCH, POST, DELETE
Access-Control-Allow-Headers: content-type
Content-Type: application/json
Date: Wed, 08 Jul 2026 09:18:46 GMT
Connection: keep-alive
Keep-Alive: timeout=5
Content-Length: 752

{
    "Welcome2": {
        "type": "object",
        "additionalProperties": false,
        "properties": {
            "book": {
                "type": "array",
                "items": {
                    "$ref": "#/definitions/Book"
                }
            }
        },
        "required": [
            "book"
        ],
        "title": "Welcome2"
    },
    "Book": {
        "type": "object",
        "additionalProperties": false,
        "properties": {
            "author": {
                "type": "string"
            },
            "category": {
                "type": "string"
            },
            "price": {
                "type": "number"
            },
            "title": {
                "type": "string"
            },
            "isbn": {
                "type": "string"
            }
        },
        "required": [
            "author",
            "category",
            "price",
            "title"
        ],
        "title": "Book"
    }
}
PASSED: day006.JSONSchemaValidation.validateJSONSchema

===============================================
    Default test
    Tests run: 1, Failures: 0, Skips: 0
===============================================


===============================================
Default suite
Total tests run: 1, Passes: 1, Failures: 0, Skips: 0
===============================================


 */

