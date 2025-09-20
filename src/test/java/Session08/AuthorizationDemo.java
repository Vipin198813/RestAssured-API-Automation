package Session08;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo {
	
//	@Test
//	public void basicAuth()
//	{
//		RequestSpecification requestSpec = RestAssured.given();
//		requestSpec.baseUri("https://postman-echo.com");
//		requestSpec.basePath("/basic-auth");
//		
//		Response response = requestSpec.auth().basic("postman", "password").get();
//		System.out.println("Response Status: " + response.statusLine());
//	}

	@Test
	public void digestAuth()
	{
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://postman-echo.com");
		requestSpec.basePath("/digest-auth");
		
		Response response = requestSpec.auth().digest("postman", "password").get();
		System.out.println("Response Status: " + response.statusLine());
	}


}
