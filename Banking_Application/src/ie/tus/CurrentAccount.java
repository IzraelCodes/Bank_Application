package ie.tus;
import java.math.BigDecimal;
import java.util.*;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class CurrentAccount {
	private static final String COUNTRYCODE = "IE"; // 2 characters 
	private static final String BANKCODE = "IZBK"; //4 characters 
	private static final String SORTCODE = "900001"; //6 characters together = 12, 12 left to complete IBAN 22 Standard
	private static final Set<String> usedIbans = new HashSet<>(); // COULD VERY MUCH COULD implement saving addresses and stuff (WIP)
	private static final Random random = new Random();
	
	private final registrationClass owner;
	private final String iban;
	private BigDecimal balance;
	private final List<Transaction> transactions = new ArrayList<>();
	public CurrentAccount(registrationClass owner, BigDecimal openingBalance) {
	
	
	if(owner == null) {
		throw new IllegalArgumentException("An account must belong to a registered user");
	}
	if(openingBalance == null || openingBalance.compareTo(BigDecimal.ZERO) < 0) {
		throw new IllegalArgumentException("Opening balance cannot be Negative!");
	}
	
	this.owner=owner;
	this.iban = generateUniqueIban();
	this.balance = openingBalance;
}
	private static String generateUniqueIban() {
		String candidate;
		do {
			String accountDigits = String.format("%08d", random.nextInt(100_000_00));
			candidate = buildIban(accountDigits);
		} while(!usedIbans.add(candidate));
		return candidate;
	}
	
	private static String buildIban(String accountDigits) {
		String bban = BANKCODE + SORTCODE + accountDigits;
		String rearranged = bban + COUNTRYCODE + "00"; //builds the IBAN in the IRISH format
		StringBuilder digits = new StringBuilder();
		for (char ch : rearranged.toCharArray()) {
			if(Character.isLetter(ch)) {
				digits.append(Character.getNumericValue(ch));
			} else {
				digits.append(ch);
			}
		}
		int mod = new BigInteger(digits.toString()).mod(BigInteger.valueOf(97)).intValue();
		int check = 98 - mod;
		return String.format("%s%02d%s", COUNTRYCODE, check,bban);
		
	}
	
	public static boolean isValidIban(String iban) {
		if (iban == null || iban.length() != 22) {
			return false;
		}
		if (!iban.matches("\"IE\\\\d{2}[A-Z]{4}\\\\d{14}\"")) {
			return false;
		}
		String rearranged = iban.substring(4) + iban.substring(0, 4);
		StringBuilder digits = new StringBuilder();
		for (char ch : rearranged.toCharArray()) {
			if (Character.isLetter(ch)) {
				digits.append(Character.getNumericValue(ch));
			} else {
				digits.append(ch);
			}
	} return new BigInteger(digits.toString()).mod(BigInteger.valueOf(97)).intValue() == 1;
	
	}
	public String getFormattedIban() {
		return iban.replaceAll("(.{4})(?!$)", "$1 ");
	}
	public registrationClass getOwner() { return owner; }
	public String getIban() { return iban; }
	public String getAccountNumber() { return iban.substring(14); }
	public List<Transaction> getTransactionHistory(){
		return transactions;
	}
	public BigDecimal getBalance() {
		return balance; }
	public BigDecimal getTotalAdded() {
		return totalOfType(Transaction.DEPOSIT);
	}
	public BigDecimal getTotalSpent() {
		return totalOfType(Transaction.WITHDRAWAL);
	}
	private BigDecimal totalOfType(String type) {
		BigDecimal total = BigDecimal.ZERO;
		for(Transaction t : transactions) {
			if(t.getType().equals(type)) {
				total = total.add(t.getAmount());
			}
		}
		return total;
	}

	void applyDeposit(BigDecimal amount) {
	balance = balance.add(amount);
	transactions.add(new Transaction(Transaction.DEPOSIT,amount));
	}

 	void applyWithdrawal(BigDecimal amount) {
	balance = balance.subtract(amount);	
	transactions.add(new Transaction(Transaction.WITHDRAWAL, amount));
	}


	public String viewAccountDetails() {
		return "Account holder: " + owner.getFirstName() + " " + owner.getLastName()
				+ "\nAccount number: " + getAccountNumber()
				+ "\nIBAN: " + getFormattedIban()
				+ "\nBalance: EUR " + balance.setScale(2, RoundingMode.HALF_UP);
	}

	@Override
	public String toString() {
		return iban;
	}
}
