package day003;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesDemo 
{
	//@Test(priority=1)
	void testCookies() 
	{
		given()
		
		.when()
		       .get("https://www.google.com")
		
		.then()
		      .cookie("AEC","AEC=AdJVEaveJ2H9WWn0ygoMlSmBo60Ju1hnUhYW60WPg7Kw82MFbWac6IjPXw")
		      .log().all();
	}
	
	@Test(priority=2)
	void getCookies() 
	{
	Response res=given()  // capture entire response in res variable
		
				.when()
				.get("https://www.google.com");
		
			
			
		//get single cookie info using java program
		
		//String cookie_Value=  res.getCookie("AEC");
		//System.out.println("Cookie Value is: "+cookie_Value);
		
		//get all cookies info using java program
		Map <String, String>cookies_values = res.getCookies();
		//System.out.println("All Cookies are: "+cookies_values.keySet());  //output: All Cookies are: [__Secure-STRP, AEC, NID, __Secure-BUCKET]
		
		//System.out.println("All Cookies are: "+cookies_values); 		     // {__Secure-STRP=ANmZwa0ddn7v1QMiEqlGYe5ZhAo9EiPDRJusM9VdbJDZPtrlyHM0WHYQknNvo9QdSNKWCiEvGs1DEIBxa1gPqAGX2KeeD7558A, 
																		     // AEC=AdJVEatnq_Ro7YHGnv4NpbXdfgtoFfJ788SiA6Lo8gD74N8cZtrZ1OuR3A, 
																		     //NID=532=eQz_mFkNr6ePH97cU-mvP64p6p-Mftnsmhru-M4C4w9iPh4UTMzMQFjjoPmp1WCXWgRXDB_j0rmjsI7Rw20cMMgKJON6PDZezgzeCTxrGZjNOBvHRsqXg2QL4fyiLyvf-tndf_Zp-0UabqNaNeJJSdV957Uo6bKcAnbh7_7RUccD_rmwCkB_pEyylxSH9w5O2ljU_jIm4fkeEfmlF1xByAM, 
																			    	//__Secure-BUCKET=CNAD}
																		
		// we will go with for loop to get all cookies info using java program
		
		for(String k: cookies_values.keySet())
		
			{
					String cookie_value= res.cookie(k);
				    System.out.println("Cookie Name is: "+k+" Cookie Value is: "+cookie_value);
			}
				
		}
}
