
package Day1_RestAssured;
import org.testng.annotations.Test;


import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

/*/given()
  		content type, set cookies, add auth, add param, set headers info etc
//when()
		get, post, put, delete

//then()
	Validations - status code, extract response, extract headers cookies and response body. 
*/

public class HttpRequests {
	
	private RequestSpecification total;

	@Test
	void getUser()
	{
			total = given()
				.baseUri("https://reqres.in/api"); // Example public API
			when()
				.get("https://reqres.in/api/users?page=2")
				.jsonPath().getInt("total");
//			.then()
//				.statusCode(200)
//				.log().all();
//				
	}

//	@Test		
//	void createUser()
//	{	
//		HashMap data = new HashMap();
//		data.put("name", "Pavan");
//		data.put("Job", "Trainer");
//		
//		given()
//			.contentType("application/json")
//			.body(data)
//		.when()
//			.post("https://reqres.in/api/users")
//		.then()
//			.statusCode(201)
//			.log().all();
//	}


}



