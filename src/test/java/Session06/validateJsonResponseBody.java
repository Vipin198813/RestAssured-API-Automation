package Session06;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class validateJsonResponseBody {
	
	@Test
	public void userListResponseBody()
	{
		RequestSpecification requestSpec = RestAssured.given();
		//Specify base URI
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("api/users?page=2");
		
		Response response = requestSpec.get();	
		ResponseBody responseBody= response.body();
		
	    //Change the response in string object
		String responseString = responseBody.asString();
		System.out.println("Response Body:" + responseString);

		// Check if content is present in the code or not. 
		
		Assert.assertEquals(responseString.contains("George"), true, "Check for content present in response");
		
		//Get Json Path view of response body
		
		JsonPath jsonPathView = responseBody.jsonPath();
		
		String FirstName = jsonPathView.get("data[0].first_name");
		
		Assert.assertEquals(FirstName, "George", "Check for presence of First name as George");
		
		
	}

}
