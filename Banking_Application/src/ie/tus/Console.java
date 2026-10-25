package ie.tus;
import java.math.BigDecimal;
import java.util.Scanner;
public class Console {

	
	private static final Scanner UserInput = new Scanner(System.in);
	private static final Bank bank = new bank();
	
	public static void main(String[]args) {
		System.out.println("=== Welcome to IZ Banking ===");
		boolean running = true;
		
		while(running) {
		System.out.println("\n1. Register");
		System.out.println("2. Log in");
		System.out.println("3. Exit");
		System.out.print("Choose an option: ");
		String choice = UserInput.nextLine().trim();
		
		switch(choice) {
		case "1":
			register();
			break;
		case "2":
			login();
			break;
		case "3":
			running = false;
			System.out.println("Goodbye");
			break;
			default:
				System.out.println("Please enter 1,2 or 3.");
			}
		}
	}
	
	private static void register() {
		System.out.println("\n--- Register ---");
		System.out.println("First name: ");
		String firstName = UserInput.nextLine();
		System.out.println("Last name: ");
		String lastName = UserInput.nextLine();
		System.out.println("Email: ");
		String email = UserInput.nextLine();
		System.out.println("Password (Min 8 Characters): ");
		String password = UserInput.nextLine();
		
		try {
			registrationClass customer = bank.register(firstName, lastName, email, password);
			System.out.println("Registered succesfully!");
			System.out.println("Your customer ID is: " + customer.getCustomerId());
		} catch(IllegalArgumentException e) {
			System.out.println("Registration failed" + e.getMessage());
		}
	}
	private static void login() {
		
	}
}
