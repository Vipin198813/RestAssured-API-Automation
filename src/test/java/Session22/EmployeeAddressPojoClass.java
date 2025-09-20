package Session22;

public class EmployeeAddressPojoClass {

	// Default public constructor is available under POJO class
//	{
//			"Street": "Park Avenue",
//			"City": "Vijaywada",
//			"State": "Andhra Pradesh",
//			"Pincode": 530013
//   	  }
	
// getter method: Using this getting method we can fetch the value of a private variable. 	
	
	private String Street;
	private String City;
	private String State;
	private	int Pincode;
	public String getStreet() {
		return Street;
	}
	public void setStreet(String street) {
		Street = street;
	}
	public String getCity() {
		return City;
	}
	public void setCity(String city) {
		City = city;
	}
	public String getState() {
		return State;
	}
	public void setState(String state) {
		State = state;
	}
	public int getPincode() {
		return Pincode;
	}
	public void setPincode(int pincode) {
		Pincode = pincode;
	}
	
	
}
