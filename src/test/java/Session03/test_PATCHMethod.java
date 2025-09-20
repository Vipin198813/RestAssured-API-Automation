package Session03;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class test_PATCHMethod {
	@Test
	public void test04_Patch()
	{	
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Neeraj");
		jsonData.put("Job", "Tester");
		
		baseURI = "https://reqres.in/api/users/104";
	    given()
	    .header("content-type", "application/json")
	    .header("x-api-key", "reqres-free-v1")
		.contentType(ContentType.JSON)
		.body(jsonData.toJSONString())
		
		.when().patch()
		
		.then().statusCode(200)
	    .log().all();
		
	}
	
}
