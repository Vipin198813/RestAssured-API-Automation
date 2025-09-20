package Session22;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class DemoNestedJsonPayload {

	@Test
	public void createUser() throws JsonProcessingException
	{
		/*
		 * {
		    "firstname" : "Suresh",
		    "lastname":"Mehra",
		    "gender": "Male",
		    "age": 30,
		    "Salary":200000.50
		    "Address":{
		     			"Street": "Park Avenue",
		     			"City":  "Vijaywada",
		     			"State": "Andhra Pradesh",
		     			"Pin code": 530013
		   	    	  }
		 * }
		 * */
		
		EmployeeNestedPojoClass emp1 = new EmployeeNestedPojoClass();
		emp1.setFirstname("Suresh");
		emp1.setLastname("Mehra");
		emp1.setAge(30);
		emp1.setGender("Male");
		emp1.setSalary(20000.50);
		
		EmployeeAddressPojoClass emp1Address = new EmployeeAddressPojoClass();
		emp1Address.setStreet("Park Avenue");
		emp1Address.setCity("Vijaywada");
		emp1Address.setState("Andhra Pradesh");
		emp1Address.setPincode(50013);
		
		emp1.setAddress(emp1Address);
		
		//convert class object to json object as string
		ObjectMapper objMapper = new ObjectMapper();
		
		String jsonPayload = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(emp1);
		
		System.out.println(jsonPayload);
		
		RequestSpecification reqSpec = RestAssured.given();
		reqSpec.baseUri("http://httpbin.org/post");
		reqSpec.contentType(ContentType.JSON);
		reqSpec.body(jsonPayload);
		
		//perform post request
		Response response = reqSpec.post();
		System.out.println("------Response Body--------");
		response.prettyPrint();
		
		
	}
	
}
