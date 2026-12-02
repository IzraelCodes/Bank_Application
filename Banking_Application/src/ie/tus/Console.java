package ie.tus;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
public class Console {

	
	private static final Scanner UserInput = new Scanner(System.in);
	private static final Bank bank = new Bank();
	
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
			System.out.println("Registration failed: " + e.getMessage());
		}
	}
	private static void login() {
		System.out.println("\n--- Log in ---");
		System.out.println("Email: ");
		String email = UserInput.nextLine();
		System.out.print("Password: ");
		String password = UserInput.nextLine();
		
		try {
			registrationClass customer = bank.login(email, password);
			System.out.println("Welcome back, " + customer.getFirstName() + "!");
			accountMenu(customer);
		} catch (IllegalArgumentException e) {
			System.out.println("Login failed: " + e.getMessage());
		}
	}
	
	 private static void accountMenu(registrationClass customer) {
	        boolean loggedIn = true;
	        
	 while(loggedIn) {
		 System.out.println("\n--- Account Menu ---");
		 System.out.println("1. Open a current account");
		 System.out.println("2. View my details and account");
		 System.out.println("3. Deposit money");
		 System.out.println("4. Withdraw money");
		 System.out.println("5. Get a card");
		 System.out.println("6. View my card");
		 System.out.println("7. Freeze card");
		 System.out.println("8. Unfreeze card");
		 System.out.println("9. Pay with card");
		 System.out.println("10. View History");
		 System.out.println("11. Log Out");
		 System.out.print("Choose an option: ");
		 String choice = UserInput.nextLine().trim();
		 
		 switch(choice) {
		 case "1":
			 openAccount(customer);
			 break;
		 case "2":
			 viewDetails(customer);
			 break;
		 case "3":
			 depositMoney(customer);
			 break;
		 case "4":
			 withdrawMoney(customer);
			 break;
		 case "5":
		 	getCard(customer);
		 	break;
		 case"6":
			 viewCard(customer);
		 	break;
		 case"7":
			 freezeCard(customer);
		 	break;
		 case"8":
			 unfreezeCard(customer);
		 	break;
		 case"9":
			 payWithCard(customer);
		 	break;
		 case"10":
			viewHistory(customer);
		 	break;
		 case "11":
			 loggedIn = false;
			 System.out.println("Logged out.");
			 break;
			 default:
				 System.out.println("Please enter a number from 1 - 11.");
				 
		 }
	 }
 }
	 
	 private static void openAccount(registrationClass customer) {
		 System.out.print("Opening balance (EUR): ");
		 String cashInput = UserInput.nextLine().trim();
		 
		 try {
			 BigDecimal openingBalance = new BigDecimal(cashInput);
			 CurrentAccount account = customer.openCurrentAccount(openingBalance);
			 System.out.println("Account opened!");
			 System.out.println(account.viewAccountDetails());
		 } catch (IllegalArgumentException e) {
			 System.out.println("Could not open account: " + e.getMessage());
		 }
	 }
	 
	 private static void viewDetails(registrationClass customer) {
		 System.out.println("\n--- Customer Details---");
		 System.out.println("Customer ID: " + customer.getCustomerId());
		 System.out.println("Name: " + customer.getFirstName() + " " + customer.getLastName());
		 System.out.println("Email: " + customer.getEmail());
		 
		 
		 System.out.println("\n--- Current Account ---");
		 CurrentAccount account = customer.getCurrentAccount();
		 if(account == null) {
			 System.out.println("You don't have an account yet. Choose option 1 to open one.");
		 } else {
			 System.out.println(account.viewAccountDetails());
		 }
	 }
	 
	 private static void depositMoney(registrationClass customer) {
		 CurrentAccount account = customer.getCurrentAccount();
		 if(account == null) {
			 System.out.print("You don't have an account yet. Choose option 1 to open one.");
			 return;
		 }
		 System.out.println("Current balance: EUR "+ account.getBalance().setScale(2,RoundingMode.HALF_UP));
		 System.out.print("Amount to deposit (EUR): ");
		 String input = UserInput.nextLine().trim();
		 
		 try {
			 BigDecimal amount = new BigDecimal(input);
			 BigDecimal newBalance = WithdrawDeposit.deposit(account, amount);
			 
			 System.out.println("Deposit successful!");
			 System.out.println("New balance: EUR" + newBalance.setScale(2, RoundingMode.HALF_UP));
		 }catch (NumberFormatException e) {
			 System.out.println("This isn't a valid amount. Enter a number like 50 or 20.50");
		 } catch (IllegalArgumentException e) {
			 System.out.println("Deposit Failed: " + e.getMessage());
		 }
	 }
	 
	 private static void withdrawMoney(registrationClass customer) {
		 CurrentAccount account = customer.getCurrentAccount();
		 if(account == null) {
			 System.out.println("You don't have an account yet. Choose option 1 to open one.");
			 String input = UserInput.nextLine();	
			 return;
		 }
		 System.out.println("Current balance: EUR " + account.getBalance().setScale(2, java.math.RoundingMode.HALF_UP));
		 System.out.print("Amount to withdraw (EUR): ");
		 String input = UserInput.nextLine().trim();
		 
	 try {
		 BigDecimal amount = new BigDecimal(input);
		 BigDecimal newBalance = WithdrawDeposit.withdraw(account, amount);
		 System.out.println("Withdrawal successful!");
		 System.out.println("New balance: EUR "+ newBalance.setScale(2, java.math.RoundingMode.HALF_UP));
	 }catch(NumberFormatException e) {
		 System.out.println("That isn't a valid amount. Enter a number like 20 or 50.10");
	 }catch(IllegalArgumentException e) {
		 System.out.println("Withdrawal failed: "+ e.getMessage());
	 }
	 }
	 private static void getCard(registrationClass customer) {
		 try {
			 BankCard card = customer.issueCard();
			 System.out.println("Card issued");
			 System.out.println("Your card number is: " + card.getFormattedCardNumber());
			 System.out.println("Card state: " + card.getState());
			 
		 } catch (IllegalArgumentException e) {
			 System.out.println("Could not issue card: " + e.getMessage());
		 }
	 }
	 private static void viewCard(registrationClass customer) {
		 BankCard card = customer.getCard();
		 if(card == null) {
			 System.out.println("You don't have a card yet. Choose option 5.");
			 return;
		 }
		 System.out.println("\n--- My Card ---");
		 System.out.println(card.viewCardDetails());
	 }
	 private static void freezeCard(registrationClass customer) {
		 BankCard card = customer.getCard();
		 if(card == null) {
			 System.out.println("You don't have a card yet. Choose option 5.");
			 return;
		 }
		 try {
			 card.freeze();
			 System.out.println("Card frozen. Card State: " + card.getState());
		 } catch (IllegalArgumentException e) {
			 System.out.println("Could not freeze card: " + e.getMessage());
		 }
	 }
	 private static void unfreezeCard(registrationClass customer) {
		 BankCard card = customer.getCard();
		 if(card == null) {
			 System.out.println("You don't have a card yet. Choose option 5.");
			 return;
			 
		 }
		 try {
			 card.unfreeze();
			 System.out.println("Card unfrozen. Card state: " +card.getState()); 
		 } catch (IllegalArgumentException e) {
			 System.out.println("Could not unfreeze card: " + e.getMessage());
		 }
	 }
	 private static void payWithCard(registrationClass customer) {
		 BankCard card = customer.getCard();
		 CurrentAccount account = customer.getCurrentAccount();
		 if(card == null || account == null) {
			 System.out.println("You need an account and a card first.");
			 return;
		 }
		 System.out.print("Payment amount (EUR): ");
		 String input = UserInput.nextLine().trim();
		 
		 try {
			 BigDecimal amount = new BigDecimal(input);
			 card.authorisePayment();
			 BigDecimal newBalance = WithdrawDeposit.withdraw(account, amount);
			 System.out.println("Payment successful!");
			 System.out.println("New balance: EUR " + newBalance.setScale(2, RoundingMode.HALF_UP));
		 }catch(NumberFormatException e) {
			 System.out.println("That isn't a valid amount. Enter a number like 50 or 20.50");
		 }catch (IllegalArgumentException e) {
			 System.out.println("Payment declined: " + e.getMessage());
		 }
	 }
	 private static void viewHistory(registrationClass customer) {
		 CurrentAccount account = customer.getCurrentAccount();
		 if(account == null) {
			 System.out.println("You don't have an account yet. Choose option 1 to open one.");
			 return;
		 }
		 System.out.println("\n --- Transaction History ---");
		 if(account.getTransactionHistory().isEmpty()) {
			 System.out.println("No transactions yet");
			 return;
			 
		 }
		 for(Transaction t : account.getTransactionHistory()) {
			 System.out.println(t.getType()+ ": EUR " + t.getAmount());
			
		 }
		 System.out.println("Total added: EUR " + account.getTotalAdded());
		 System.out.println("Total spent: EUR " +account.getTotalSpent());
	 }
}
