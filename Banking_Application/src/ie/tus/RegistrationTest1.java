package ie.tus;

public class RegistrationTest1 {

	public static void main(String[] args) {
		
		//Successful Iteration
		
		 registrationClass customer = new registrationClass("C0001", "Izzy", "Smith", "Izzy@Example.com", "password123");
         System.out.println("OK, registered: " + customer);
         System.out.println("Email stored as: " + customer.getEmail());
         System.out.println("");
         
         //1. Incorrect Email standard
         try {
        	 
         
         registrationClass customer2 = new registrationClass("C0002", "izzy", "Smith", "Izzybob.com", "Password123");
         System.out.println("Failure to register!: ");
         } catch(IllegalArgumentException e) {
         System.out.println("Ok, sign in Rejected Invalid Email type. " + e.getMessage());
         System.out.println("");
         
         }
         //2. Missing first name
         
         registrationClass customer3 = new registrationClass("C0003", "", "Smith", "Izzy@Example.com", "password123");
         System.out.println("Failure to register!: Missing first name");
         System.out.println("Please enter a first name.");
         System.out.println("");
         
         //Program stops before it reaches the 2. as the error exception basically crashes the code.
	}
}
