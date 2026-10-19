package ie.tus;

public class RegistrationTest1 {

	public static void main(String[] args) {
		
		//Successful Iteration
		
		 registrationClass customer = new registrationClass("C0001", "Izzy", "Smith", "Izzy@Example.com", "password123");
         System.out.println("OK, registered: " + customer);
         System.out.println("Email stored as: " + customer.getEmail());
         System.out.println("");
         
         //1. Incorrect Email standard.
         try {
        	 
         
         registrationClass customer2 = new registrationClass("C0002", "izzy", "Smith", "Izzybob.com", "Password123");
         System.out.println("Failure to register!: ");
         } catch(IllegalArgumentException e) {
         System.out.println("Ok, sign in Rejected Invalid Email type. " + e.getMessage());
         System.out.println("");
         }
         
         //2. Missing first name.
         
         try {
         registrationClass customer3 = new registrationClass("C0003", "", "Smith", "Izzy@Example.com", "password123");
         System.out.println("Failure to register!: Missing first name");
         } catch(IllegalArgumentException e) {
         System.out.println("Rejected Missing name. " + e.getMessage());
         System.out.println("");
         }
         
         //3. Missing surname.
         
         try {
         registrationClass customer4 = new registrationClass("C0004", "Izzy", "", "Izzy@Example.com", "password123");
         System.out.println("Failure to register!: missing surname");
         } catch(IllegalArgumentException e) {
         System.out.println("Rejected missing surname. " + e.getMessage());
         System.out.println("");
         }
         
         //4. No password AKA NULL
         
         try {
        	 registrationClass customer5 = new registrationClass("C0005", "Izzy", "Smith", "Izzy@Example.com", "");
        	 System.out.println("Failure to register!: Null password"); 
         } catch(IllegalArgumentException e) {
        	 System.out.println("Rejected missing password. " + e.getMessage());
        	 System.out.println("");
         }
         
         //5. Short password length 
         
         try {
        	 registrationClass customer6 = new registrationClass("C0006", "Izzy", "Smith", "Izzy@Example.com", "Bap21");
        	 System.out.println("Failure to register!: Password length to short");	 
         } catch(IllegalArgumentException e) {
        	 System.out.println("Rejected password length too short. " + e.getMessage());
        	 System.out.println("");
         }
	}
}
