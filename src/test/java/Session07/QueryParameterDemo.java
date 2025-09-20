package Session07;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class QueryParameterDemo {
	
	@Test
	public void filterData()
	{
	
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("api/users");
		requestSpec.queryParam("page", 2).queryParam("id", 10);
		requestSpec.header("x-api-key", "reqres-free-v1");
		
		// perform get request
		Response response = requestSpec.get();
		String responsebodyString = response.getBody().asString();
		System.out.println(responsebodyString);
		
		//Get Json path view of the response body
		JsonPath jsonPathView = response.jsonPath();
		String first_name = jsonPathView.get("data.first_name");
		System.out.println("first_name: " +first_name);
		
		//Use assert
		Assert.assertEquals(first_name, "Byron", "First_name not matched");
		
		
		QueryableRequestSpecification QuerySpec= SpecificationQuerier.query(requestSpec);
		
		//Retrieve base URI and Path
		String retrieveBaseURI = QuerySpec.getBaseUri();
		String retrieveBasePath = QuerySpec.getBasePath();
		String retrieveBody = QuerySpec.getBody();
		
		System.out.println("Base URI: " +retrieveBaseURI);
		System.out.println("Base Path: " +retrieveBasePath);
		System.out.println("Response Body: " +retrieveBody);
		
		//Retrieve all headers
		
		
		
		
		
		
	}

}
