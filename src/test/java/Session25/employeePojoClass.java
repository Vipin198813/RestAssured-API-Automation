package Session25;

//import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(value = {"FirstName","gender","fullName"})
public class employeePojoClass {
	
	/* JSON Schema	
	 * {
	 *   "firstname" : "Suresh",
	 *   "lastname":"Mehra",
	 *   "gender": "Male",
	 *   "age": 30,
	 *   "Salary":200000.50
	 * }
	 */
	private String FirstName;
	private String lastname;
	private String gender;
	private int age;
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private double salary;
	private boolean isMarried;
//	@JsonIgnore
	private String fullName;
	
	
	public String getFirstName() {
		return FirstName;
	}
	public void setFirstName(String firstName) {
		FirstName = firstName;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public boolean isMarried() {
		return isMarried;
	}
	public void setMarried(boolean isMarried) {
		this.isMarried = isMarried;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	
}
