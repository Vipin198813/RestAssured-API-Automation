package Session20_CreatePOJOClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class EmployeeSerializationAndDeserializationDemo {

	@Test
	public void CreateJSONObjectFromEmployeeClassObject() throws JsonProcessingException
	{
		Employee Emp1 = new Employee();
		Emp1.setFirstname("Suresh");
		Emp1.setLastname("Mehra");
		Emp1.setGender("Male");
		Emp1.setAge(30);
		Emp1.setSalary(30000.50);
		
		//Employee class object to json payload as string
		ObjectMapper objMapper = new ObjectMapper();
		String employeeJson = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(Emp1);
		System.out.println(employeeJson);
	
		//Create Request Specification
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("http:httpbin.org/post");
		requestSpec.contentType(ContentType.JSON);
		requestSpec.body(employeeJson);
		
		Response response = requestSpec.post();
		
//		response.prettyPrint();
		System.out.println(response.getStatusCode());
//		Assert.assertEquals(response.statusCode(), 200, "Check for Status code");
		
	}
}
