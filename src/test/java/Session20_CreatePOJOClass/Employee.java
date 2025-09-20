package Session20_CreatePOJOClass;

public class Employee {

	/* JSON Schema	
	 * {
	 *   "firstname" : "Suresh",
	 *   "lastname":"Mehra",
	 *   "gender": "Male",
	 *   "age": 30,
	 *   "Salary":200000.50
	 * }
	 */
	
//	Serialization - Covert class object to JSON object. It can be achieved using Jackson API
//	De-serialization - Convert JSON object to class object	
	

		private String firstname;
		private String lastname;
		private String gender;
		private int age;
		private double salary;

		// Getters and Setters
		public String getFirstname() {
			return firstname;
		}

		public void setFirstname(String firstname) {
			this.firstname = firstname;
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
	}

