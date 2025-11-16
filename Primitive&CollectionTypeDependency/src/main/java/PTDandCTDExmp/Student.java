package PTDandCTDExmp;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	private String name;
	
	private List<String> phone;
	private Set<String> address;
	private Map<String,String> courses;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getPhone() {
		return phone;
	}
	public void setPhone(List<String> phone) {
		this.phone = phone;
	}
	public Set<String> getAddress() {
		return address;
	}
	public void setAddress(Set<String> adress) {
		this.address = adress;
	}
	public Map<String, String> getCourses() {
		return courses;
	}
	public void setCourses(Map<String, String> courses) {
		this.courses = courses;
	}
	
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", phone=" + phone + ", address=" + address + ", courses=" + courses + "]";
	}
	
	
	
	
}
