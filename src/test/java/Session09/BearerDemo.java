package Session09;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BearerDemo {

		@Test
		public void bearerToken()
		{
			RequestSpecification requestSpec = RestAssured.given();
			requestSpec.baseUri("https://gorest.co.in/");
			requestSpec.basePath("/public/v2/users");
			
			JSONObject payload = new JSONObject();
			payload.put("name","Vipin");
			payload.put("gender","male");
			payload.put("email","vipin@yopmail.com");
			payload.put("status", "active");
			
			String AuthToken = "Bearer c4f155a3e2a329bd5246b4db990ad3c02c7126c25380ac14e4f6a0ed66b7b0a5";
			requestSpec.header("Authorization",AuthToken)
			.contentType(ContentType.JSON)
			.body(payload.toJSONString());
			
			Response response = requestSpec.post();
			System.out.println(response.statusLine());
			System.out.println(response.statusCode());
			
			
			
		}
}
