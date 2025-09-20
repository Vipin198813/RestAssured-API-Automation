package Session18FileUploadDemo;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class fileUploadDemo {

	@Test
	public void UploadFile()
	{
		//Create file object
		File testFileUpload = new File("/Users/vipinkumarrathore/Desktop/TestFile.rtf");
		
		//Create Request Specification
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("http://httpbin.org/post");
		requestSpec.multiPart("file", testFileUpload);
		Response response = requestSpec.post();
		
		//Print Response Body
		response.prettyPrint();
		
		//Validate Status code
		Assert.assertEquals(response.statusCode(),200,"Check for the status code");
		
		
	}
}
