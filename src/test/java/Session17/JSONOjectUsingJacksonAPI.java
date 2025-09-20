package Session17;

import java.util.Iterator;
import java.util.Map.Entry;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JSONOjectUsingJacksonAPI {


	@Test
	public void createUser()
	{

		//		https://reqres.in/api/users
		//Create ObjectMapper class instance
		ObjectMapper objectMapper = new ObjectMapper();

		//Create object node i.e. json node
		ObjectNode userDetails = objectMapper.createObjectNode();
		userDetails.put("firstname", "Vipin");
		userDetails.put("lastname", "Rathore");
		userDetails.put("age", 27);
		userDetails.put("Salary", 100000);
		userDetails.put("IsMarried", false);

		ObjectNode techskills = objectMapper.createObjectNode();
		techskills.put("Programming Language", "Java");
		techskills.put("WebAutomation", "Selenium");
		techskills.put("API Testing", "Rest Assured");

		userDetails.set("Tech Skills", techskills);

		try
		{
			String userDetailsAsString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(userDetails);
			System.out.println("Create Json node is" +userDetailsAsString);
		}
		catch(JsonProcessingException e)
		{
			e.printStackTrace();
		}	

		String firstname = userDetails.get("firstname").asText();
		System.out.println("Value of first name field is: "+firstname);

		String webAutomation = userDetails.get("Tech Skills").get("WebAutomation").asText();
		System.out.println("Technical Skills: " +webAutomation);

		System.out.println("Print all the field names------\n");
		Iterator<String> fieldnameIterator = userDetails.fieldNames();
		while(fieldnameIterator.hasNext())
		{
			System.out.println(fieldnameIterator.next());
		}

		System.out.println("Print all the field values------\n");
		Iterator<JsonNode> fieldValuesIterator = userDetails.elements();
		while(fieldValuesIterator.hasNext())
		{
			System.out.println(fieldValuesIterator.next());
		}

		System.out.println("-------FIELD NAMES WITH VALUES------\n");
		Iterator<Entry<String, JsonNode>> keyValueEnteries = userDetails.fields();
		while(keyValueEnteries.hasNext())
		{
			Entry<String, JsonNode> node= keyValueEnteries.next();
			System.out.println(node.getKey()+ ":" +node.getValue());

		}

		//REMOVE FIELDS FROM JSON OBJECT OR OBJECT NODE
		String RemovedValue = userDetails.remove("firstname").asText();
		System.out.println("Removed value: "+RemovedValue);

		// UPDATE A KEY VALUE
		userDetails.put("lastname", "Sharma");
		//USER DETAILS AFTER REMOVE METHOD
		try
		{
			String userDetailsAsString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(userDetails);
			System.out.println("Create Json node is\n: " +userDetailsAsString);
		}
		catch(JsonProcessingException e)
		{
			e.printStackTrace();
		}	

	}

}
