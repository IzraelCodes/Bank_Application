package ie.tus;
import java.util.HashMap;
import java.util.Map;
public class Bank {

	private final Map<String, registrationClass> customers = new HashMap<>();
	private int nextId = 10000001;
	
	public registrationClass register(String firstName, String lastName, String email, String password) {
		String key = (email == null) ? "" :email.trim().toLowerCase();
		if (customers.containsKey(key)) {
			throw new IllegalArgumentException("An account with this email already exists!");
		}
		 //registration
		registrationClass customer = new registrationClass(String.valueOf(nextId), firstName, lastName, key, password);
		nextId++; // only moves if the con didn't throw
		customers.put(customer.getEmail(), customer);
		return customer;
	}
		// Login
	public registrationClass login(String email, String password) {
		String key = (email == null)? "" : email.trim().toLowerCase();
		registrationClass customer = customers.get(key);
		if(customer == null || !customer.getPassword().equals(password)) {
		throw new IllegalArgumentException("Invalid email or password!");	
		}
		return customer;
	}
}
