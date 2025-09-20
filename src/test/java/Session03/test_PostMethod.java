package Session03;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;



public class test_PostMethod {
	
	@Test	
	public void test03_Post()
	{	
		JSONObject jsonData = new JSONObject();
		jsonData.put("name", "Vipin");
		jsonData.put("Job", "QA");
		
		baseURI = "https://reqres.in/api/users";
	    given()
	    .header("content-type", "application/json")
	    .header("x-api-key", "reqres-free-v1")
		.contentType(ContentType.JSON)
		.body(jsonData.toJSONString())
		
		.when().post()
		
		.then().statusCode(201)
	    .log().all();
		
	}
}
