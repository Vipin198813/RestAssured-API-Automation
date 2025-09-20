package Session28;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class DemoAddHeaderInRequest {

	@Test
	public void testMethod()
	{
		RequestSpecification requestSpec = RestAssured.given();
//		requestSpec.header("Header1", "Value1");
//		requestSpec.log().headers();
//		requestSpec.baseUri("https://reqres.in/api/users?page=1");
//		
//		requestSpec.get();
		Map<String,String> requestHeader = new HashMap<>();
		requestHeader.put("header1", "value1");
		requestHeader.put("Header2", "Value2");
		
		requestSpec.headers(requestHeader);
		requestSpec.log().headers();
		requestSpec.baseUri("https://reqres.in/api/users?page=1");
		requestSpec.get();
		
		Response response = requestSpec.get();
		
		Assert.assertEquals(response.statusCode(), 200);
		
		
		
		
		
	}
	
}
