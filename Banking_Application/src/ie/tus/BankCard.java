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
}
