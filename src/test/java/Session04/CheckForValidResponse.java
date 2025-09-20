package Session04;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CheckForValidResponse {

	@Test	
	public void getSingleUser()
	{
		// specify base URI
		RestAssured.baseURI = "https://reqres.in/api/users/2";
		
		//Get Request Specification  of the request
		RequestSpecification requestSpec = RestAssured.given()
				.header("x-api-key", "reqres-free-v1");
	
		// Call get Method
		Response response = requestSpec.get();
		
		// Get Response code
		int statusCode = response.getStatusCode();
		
		//Validate expected Response code with actual response
		Assert.assertEquals(statusCode, 200);	
		
		String statusLine = response.getStatusLine();
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK", "Incorrect status line returned");
	}
	
	
}
