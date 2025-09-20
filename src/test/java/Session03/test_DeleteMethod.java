package Session03;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class test_DeleteMethod {
	@Test
	public void test04_delete()
	{	
		
		baseURI = "https://reqres.in/api/users/104";
	    given()
	   	    .header("x-api-key", "reqres-free-v1")
		.when().delete()
		
		.then().statusCode(204)
	    .log().all();
		
	}

}
