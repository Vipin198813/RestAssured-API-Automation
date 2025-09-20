package Session03;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class test01_GetMethod {

	@Test
	public void GetTest01()
	{
		Response res = get("https://reqres.in/api/users?page=2");
		System.out.println(res.asString());
		System.out.println(res.getStatusCode());
		System.out.println(res.getBody());
		System.out.println(res.getTime());
		System.out.println(res.getHeader("Content-Type"));
		
//		Validate status code. Expected Status code = 200
		int ExpectedStatusCode = 200;
		int ActualStatusCode = res.getStatusCode();
		Assert.assertEquals(ExpectedStatusCode,ActualStatusCode);
		
	}
	
	@Test	
	public void GetTest02()
	{
//		Give, when and then
		baseURI = "https://reqres.in/api/users?page=2";
		given().queryParam("page","2")
		.when().get()
		.then().statusCode(200);
		
	}
}
