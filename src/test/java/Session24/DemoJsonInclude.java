package Session24;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DemoJsonInclude {

	@Test
	public void testMethod1() throws JsonProcessingException
	{
		employeePojoClass Emp1 = new employeePojoClass();
		Emp1.setFirstname("Suresh");
		//Emp1.setLastname("Mehra");
		Emp1.setGender("Male");
		Emp1.setAge(30);
		Emp1.setSalary(30000.50);
		Emp1.setMarried(true);
		
		//Empty String
		String[] hobbies = new String[2];
		hobbies[0] = "Music";
		hobbies[1] = "Playing";
		Emp1.setHobbies(hobbies);

		//Empty List
		List<String> Degrees = new ArrayList<String>();
		Degrees.add("BCA");
		Degrees.add("MCA");
		Emp1.setDegrees(Degrees);
		
		//Empty Map
		Map<String,String> familyMembers = new HashMap<>();
        familyMembers.put("1", "Mother");
        familyMembers.put("2", "Father");
		Emp1.setFamilyMembers(familyMembers);
		
		
		//Convert employee json class to json payload as string
		ObjectMapper  objMapper = new ObjectMapper();
		
		String employeeJson = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(Emp1);
		System.out.println(employeeJson);
		
	}
	
}
