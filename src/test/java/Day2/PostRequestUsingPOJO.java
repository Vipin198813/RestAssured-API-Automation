package Day2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

public class PostRequestUsingPOJO {
	
	String name;
	String job;
//	String phone;
//	String courses[];
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getjob() {
		return job;
	}
	public void setjob(String Job) {
		this.job = job;
	}
//	public String getPhone() {
//		return phone;
//	}
//	public void setPhone(String phone) {
//		this.phone = phone;
//	}
//	public String[] getCourses() {
//		return courses;
//	}
//	public void setCourses(String[] courses) {
//		this.courses = courses;
//	}
 
	

}
