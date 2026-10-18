package ie.tus;

public class RegistrationTest1 {

	public static void main(String[] args) {
		
		//Successful Iteration
		
		 registrationClass customer = new registrationClass("C0001", "Izzy", "Smith", "Izzy@Example.com", "password123");
         System.out.println("OK, registered: " + customer);
         System.out.println("Email stored as: " + customer.getEmail());
         System.out.println("");
         
         //1. Incorrect Email standard
         
         registrationClass customer2 = new registrationClass("C0002", "izzy", "Smith", "Izzybob.com", "Password123");
         System.out.println("Failure to register!: ");
         System.out.println("Please use a real Email address");
         System.out.println("");
         
         
	}
}
