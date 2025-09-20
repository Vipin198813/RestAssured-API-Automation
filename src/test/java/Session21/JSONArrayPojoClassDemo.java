package Session21;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Session20_CreatePOJOClass.Employee;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class JSONArrayPojoClassDemo {

	/* JSON Schema	
	 
	  {
  		"firstname" : "Suresh",
	    "lastname":"Mehra",
	    "gender": "Male",
	    "age": 30,
	    "Salary":200000.50
	  }
	  {
  		"firstname" : "Rama",
	    "lastname":"Singh",
	    "gender": "Male",
	    "age": 35,
	    "Salary":10000
	  }
	  {
  		"firstname" : "Sita",
	    "lastname":"Gupta",
	    "gender": "Female",
	    "age": 25,
	    "Salary":300000.50
	  }
	 */
	@Test
	public void createEmployeesJsonArray() throws JsonProcessingException
	{
		//create first employee object
		Employee emp1 = new Employee();
		emp1.setFirstname("Suresh");
		emp1.setLastname("Mehra");
		emp1.setAge(30);
		emp1.setGender("Male");
		emp1.setSalary(20000.50);
		
		//create second employee object
		Employee emp2 = new Employee();
		emp2.setFirstname("Rama");
		emp2.setLastname("Singh");
		emp2.setAge(35);
		emp2.setGender("Male");
		emp2.setSalary(10000);
		
		//create third employee object
		Employee emp3 = new Employee();
		emp3.setFirstname("Sita");
		emp3.setLastname("Gupta");
		emp3.setAge(25);
		emp3.setGender("Female");
		emp3.setSalary(30000);
		
		//Create list of Employees
		List <Employee> listOfEmployee = new ArrayList<Employee>();
		listOfEmployee.add(emp1);
		listOfEmployee.add(emp2);
		listOfEmployee.add(emp3);
		
		//Convert employee class objects to json array payload as string
		ObjectMapper objMapper = new ObjectMapper();
		
		String jsonArrayPayload = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(listOfEmployee);
		System.out.println("Employee class object to json arry payload");
		System.out.println(jsonArrayPayload);
		
		//Create Request Specification
		RequestSpecification reqSpec = RestAssured.given();
		
		//Specify URL
		reqSpec.baseUri("http://httpbin.org/post");
		reqSpec.contentType(ContentType.JSON);
		reqSpec.header("x-api-key", "reqres-free-v1");
		reqSpec.body(jsonArrayPayload);
		
		Response response = reqSpec.post();
		System.out.println("=------ RESPONSE BODY ----------=");
		response.prettyPrint();
		
		//Add assert statement to verify the code
		Assert.assertEquals(response.statusCode(), 200 , "Check for the POST status code");
		
		//Convert Json Array to Employee class object (De-serialization)
		ResponseBody responseBody = response.getBody();
		// System.out.println(responseBody.asString());
		
		JsonPath jsonPathView = responseBody.jsonPath();		
		List<Employee> allEmployee = jsonPathView.getList("json", Employee.class);
		
		for (Employee emp : allEmployee) {
		    if (emp != null) {
		        System.out.println(emp.getLastname()); // Or whatever you're doing
		    } else {
		        System.out.println("Null employee found, skipping...");
		    }
		}
	}
	
}
