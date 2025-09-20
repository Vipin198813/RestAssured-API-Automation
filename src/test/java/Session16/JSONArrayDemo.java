package Session16;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class JSONArrayDemo {
	
	@Test
	public void createUserUsingJSONArray()
	{
		//Create JSON Objects from users 
		JSONObject user1 = new JSONObject();
		user1.put("firstName", "Prachi");
		user1.put("lastName", "Gupta");
		user1.put("age", 28);
		user1.put("salary", 10000);
		
		JSONObject user2 = new JSONObject();
		user2.put("firstName", "Vipin");
		user2.put("lastName", "Rathore");
		user2.put("age", 35);
		user2.put("salary", 100000);
		
		JSONObject user3 = new JSONObject();
		user3.put("firstName", "Mukesh");
		user3.put("lastName", "Sharma");
		user3.put("age", 45);
		user3.put("salary",81000);
		
		JSONArray UsersPayload = new JSONArray();
		UsersPayload.add(user1);
		UsersPayload.add(user2);
		UsersPayload.add(user3);

		//Create Request Specification
		
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://reqres.in/api/users");
		requestSpec.contentType(ContentType.JSON);
		requestSpec.header("x-api-key", "reqres-free-v1");
		requestSpec.body(UsersPayload);
		
		Response response = requestSpec.post();
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(),201, "Status code checked");
		
		
	}

}
