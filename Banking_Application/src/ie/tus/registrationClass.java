package ie.tus;

public class registrationClass {
	
	private final String customerId;
	private final String firstName;
	private final String lastName;
	private final String email;
	private final String password;
	
	public registrationClass(String customerId, String firstName, String lastName, String email, String password) {
		if(isBlank(firstName) || isBlank(lastName)) {
			throw new IllegalArgumentException("First and last name are required!. ");
		}
	}
}
