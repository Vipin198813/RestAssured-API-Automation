package Session05;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class validateResponseHeader {

	@Test
	public void getSingleUser()
	{
		//Get Request Specification
		RequestSpecification requestSpec = RestAssured.given();
		
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("api/users/2");
		
		Response response = requestSpec.get();
		
		//validate response header
		String contentType=  response.getHeader("Content-Type");
		String Connection = response.getHeader("Connection");
//		System.out.println("Value of content type:" +contentType);
		
		Headers headersList = response.getHeaders();
		
		//Read all the header keys from headers and print them
		for(Header header: headersList)
		{
			System.out.println(header.getName() + ":"+header.getValue());
		}
		
		//Validate header content type
		System.out.println("Asserting Content-Type header: Expected = application/json; charset=utf-8, Actual = " + contentType);
		Assert.assertEquals(contentType, "application/json; charset=utf-8", "Header content type mismatch");
		System.out.println("Connection header: " + Connection);
	}
	
}
