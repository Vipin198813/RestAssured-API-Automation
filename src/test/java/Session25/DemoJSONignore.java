package Session25;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Session25.employeePojoClass;

public class DemoJSONignore {

	@Test
	public void testMethod1() throws JsonProcessingException
	{
		employeePojoClass Emp1 = new employeePojoClass();
		Emp1.setFirstName("Suresh");
		Emp1.setLastname("Mehra");
		Emp1.setGender("Male");
		Emp1.setAge(30);
		Emp1.setSalary(30000.50);
		Emp1.setMarried(true);
		Emp1.setFullName("Suresh Mehra");
		
		//Convert employee json class to json payload(byte stream - Serialization) as string
		ObjectMapper  objMapper = new ObjectMapper();
		
		String employeeJson = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(Emp1);
		System.out.println(employeeJson);
		
		//De-serialization : Json Payload String to Employee class Object
		String payload = "{\n"
				+ "  \"lastname\" : \"Mehra\",\n"
				+ "  \"gender\" : \"Male\",\n"
				+ "  \"age\" : 30,\n"
				+ "  \"salary\" : 30000.5,\n"
				+ "  \"fullName\" : \"Suresh Mehra\",\n"
				+ "  \"firstName\" : \"Suresh\",\n"
				+ "  \"married\" : true\n"
				+ "}";
		
		employeePojoClass emp2 = objMapper.readValue(payload, employeePojoClass.class);
		System.out.println("------Print After JSON Object to Class Object----------");
		System.out.println("FirstName: "+emp2.getFirstName());
		System.out.println("LastName : "+emp2.getLastname());
		System.out.println("Age : "+emp2.getAge());
		System.out.println("Salary : "+emp2.getSalary());
		System.out.println("Full Name: "+emp2.getFullName());
		System.out.println("Gender: "+emp2.getGender());
		System.out.println("Married: "+emp2.isMarried());
		
		
		
		
	}
}
