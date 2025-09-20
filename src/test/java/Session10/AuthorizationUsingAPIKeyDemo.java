package Session10;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationUsingAPIKeyDemo {
	
	@Test
	public void GetWeatherDataByCity()
	{
		//https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={API key}
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://api.openweathermap.org");
		requestSpec.basePath("/data/2.5/weather");
		requestSpec.queryParam("q", "Delhi").queryParam("appid", "046c6ce78d657fe9a50a5acab09c00c7");
		Response response = requestSpec.get();
		
		System.out.println(response.getBody().asString());
		System.out.println(response.statusLine());
		System.out.println(response.statusCode());
		
		
	}

	
}
