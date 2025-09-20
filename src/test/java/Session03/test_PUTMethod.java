package Session03;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class test_PUTMethod {

	@Test	
	public void test03_Put()
	{	
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Sheetal");
		jsonData.put("Job", "Teacher");
		
		baseURI = "https://reqres.in/api/users/104";
	    given()
	    .header("content-type", "application/json")
	    .header("x-api-key", "reqres-free-v1")
		.contentType(ContentType.JSON)
		.body(jsonData.toJSONString())
		
		.when().put()
		
		.then().statusCode(200)
	    .log().all();
		
	}
}
