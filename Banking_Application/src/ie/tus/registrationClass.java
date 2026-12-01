package ie.tus;
import java.math.BigDecimal;
public class registrationClass {
	// forgot to detail my commit
	private final String customerId; //Might make it randomised not to sure yet
	private final String firstName;
	private final String lastName;
	private final String email;
	private final String password;
	private CurrentAccount currentAccount;
	private BankCard card;
	
	public registrationClass(String customerId, String firstName, String lastName, String email, String password) {
		if(isBlank(firstName) || isBlank(lastName)) {
			throw new IllegalArgumentException("First and last name are required!. ");
		}
		if(isBlank(email) || !email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
			throw new IllegalArgumentException("A valid email address is required!");
		}
		if(password == null || password.length() < 8) {
			throw new IllegalArgumentException("Password must be at least 8 characters long!");
		}
		this.customerId = customerId;
		this.firstName = firstName;
		this.lastName =  lastName;
		this.email = email.trim().toLowerCase();
		this.password = password;
		
	}
	private static boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}
	
	public String getCustomerId() {
	return customerId; }
	
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getEmail() {
		return email;
	}
	public String getPassword() {
		return password;
	}
	
	public CurrentAccount openCurrentAccount(BigDecimal openingBalance) {
		if(currentAccount != null) {
			throw new IllegalArgumentException("Customer already has a current account!");
		}
		currentAccount = new CurrentAccount(this, openingBalance);
		return currentAccount;
	}
	
	public CurrentAccount getCurrentAccount() {
		return currentAccount;
	}
	public BankCard issueCard() {
		if (currentAccount == null) {
			throw new IllegalArgumentException("You need a live current account before getting a card!");
		}
		if (card != null) {
			throw new IllegalArgumentException("You already have a card");
		}
		card = new BankCard(this);
		return card;
	}
	public BankCard getCard() {
		return card;
	}
	@Override
	public String toString() {
		return customerId + ": " + firstName + " " + lastName + " " + " (" + email + ") ";
	}
}
