package Session14;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.*;

public class validateXMLResponse {

	@Test
	public void addPet()
	{
		String JSONData = "{\n"
				+ "  \"id\": 0,\n"
				+ "  \"category\": {\n"
				+ "    \"id\": 0,\n"
				+ "    \"name\": \"string\"\n"
				+ "  },\n"
				+ "  \"name\": \"doggie\",\n"
				+ "  \"photoUrls\": [\n"
				+ "    \"string\"\n"
				+ "  ],\n"
				+ "  \"tags\": [\n"
				+ "    {\n"
				+ "      \"id\": 0,\n"
				+ "      \"name\": \"string\"\n"
				+ "    }\n"
				+ "  ],\n"
				+ "  \"status\": \"available\"\n"
				+ "}";
		
		String xmlRequestBody = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
				+ "<Pet>\n"
				+ "	<id>0</id>\n"
				+ "	<Category>\n"
				+ "		<id>0</id>\n"
				+ "		<name>string</name>\n"
				+ "	</Category>\n"
				+ "	<name>doggie</name>\n"
				+ "	<photoUrls>\n"
				+ "		<photoUrl>string</photoUrl>\n"
				+ "	</photoUrls>\n"
				+ "	<tags>\n"
				+ "		<Tag>\n"
				+ "			<id>0</id>\n"
				+ "			<name>string</name>\n"
				+ "		</Tag>\n"
				+ "	</tags>\n"
				+ "	<status>available</status>\n"
				+ "</Pet>";
		
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://petstore.swagger.io");
		requestSpec.basePath("/v2/pet");
		requestSpec.header("accept","application/xml");
		requestSpec.header("Content-Type","application/xml");
		requestSpec.body(xmlRequestBody);
		
		Response response = requestSpec.post();
		
		response.prettyPrint();
		
//		System.out.println("Response body: "+response.body());
		
		//verify status code
		Assert.assertEquals(response.statusCode(), 200,"Expected status code not received");
		
		response.then().body("Pet.name", Matchers.equalTo("doggie"));
		
	}
	
}
