package core_classes;

public class User {
	
	private String userId;
	private String name;
	private String phoneNumber;
	private String email;
	
	public User(String userId, String name, String phoneNumber, String email) {
		this.userId = userId;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	public String getUserId() {
		return userId;
	}
	
	public String getName() {
		return name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	public String getEmail() {
		return email;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void displayUserDetails() {
		System.out.println("UserId: " +userId);
		System.out.println("UserName: " +name);
		System.out.println("PhoneNumber: " +phoneNumber);
		System.out.println("Email: " +email);
	}
}
