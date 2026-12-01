package ie.tus;
//Will be mainly used for the whole state of the PHYSICAL card. It will have overlapping features like the currentAccount
// Current account and the physical card arent the same they work together. So freezing the physical card wouldnt freeze the whole current account.

import java.util.*;

public class BankCard {

	private static final Set<String> usedCardNumbers = new HashSet<>();
	private static final Random random = new Random();

	private final registrationClass owner;
	private final String cardNumber;
	private boolean frozen; //States = false = active/ true = frozen
	
	public BankCard(registrationClass owner) {
		if(owner == null) {
			throw new IllegalArgumentException("A card must belong to a registered customer!");
		}
		this.owner=owner;
		this.cardNumber = generateUniqueCardNumber();
		this.frozen = false;
	}
	private static String generateUniqueCardNumber() {
		String candidate;
		do {
			StringBuilder sb = new StringBuilder("4");
			for(int i = 0; i < 14; i++) {
				sb.append(random.nextInt(10));
			}
			sb.append(luhnCheckDigit(sb.toString()));
			candidate = sb.toString();
		}while(!usedCardNumbers.add(candidate));
		return candidate;
	}
	
	private static int luhnCheckDigit(String partial) {
		int sum = 0;
		boolean doubleIt = true;
		for(int i = partial.length()- 1; i>= 0; i--) {
			int digit = partial.charAt(i)- '0';
			if(doubleIt) {
				digit*= 2;
				if(digit > 9) {
					digit-= 9;
				}
			}
			sum += digit;
			doubleIt = !doubleIt;
		}
		return (10 - (sum % 10))% 10;
	}
public void freeze() {
	if(frozen) {
		throw new IllegalArgumentException("Your card is already frozen!");
		
	}
	frozen = true;
	}
public void unfreeze() {
	if (!frozen) {
		throw new IllegalArgumentException("Your card isn't frozen");
		
	}
	frozen = false; // will re - emplement the card number I thought IBAN and card number were the same thing give or take COMPLETELY different
}
public String getState() {
	return frozen ? "FROZEN": "ACTIVE";
}
public String getFormattedCardNumber() {
	return cardNumber.replaceAll("(.{4})(?!$)", "$1 ");
	
}
public String getMaskedCardNumber() {
	return "**** **** **** " + cardNumber.substring(12);
}
public void authorisePayment() {
	if(frozen) {
		throw new IllegalArgumentException("Your card is frozen. Unfreeze it to make payments.");
	}
}
public String viewCardDetails() {
	return "Card holder: " + owner.getFirstName() + " " + owner.getLastName() +
			"\nCard number: " + getMaskedCardNumber() + 
			"\nCard state: " + getState();
}
public String getCardNumber() {return cardNumber;}
public registrationClass getOwner() {return owner;}
}
