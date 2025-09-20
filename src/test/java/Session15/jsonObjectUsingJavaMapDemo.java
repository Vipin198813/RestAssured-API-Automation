package Session15;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class jsonObjectUsingJavaMapDemo {

	@Test
	public void createAuthToken()
	{
		//create JSON Object using Java map
//		curl -X POST \
//		  https://restful-booker.herokuapp.com/auth \
//		  -H 'Content-Type: application/json' \
//		  -d '{
//		    "username" : "admin",
//		    "password" : "password123"
//		}'
		
		Map<String, String> authToken = new HashMap<String, String>();
		authToken.put("username","admin");
		authToken.put("password","password123");
		
		Response response = RestAssured.given().baseUri("https://restful-booker.herokuapp.com/auth")
		.contentType(ContentType.JSON)
		.body(authToken).post();
		
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(),200, "Check response code");
		
	}
}
