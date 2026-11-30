package ie.tus;
//Will be mainly used for the whole state of the PHYSICAL card. It will have overlapping features like the currentAccount
// Current account and the physical card arent the same they work together. So freezing the physical card wouldnt freeze the whole current account.

import java.util.*;

public class BankCard {


	private final registrationClass owner;
	private boolean frozen; //States = false = active/ true = frozen
	
	public BankCard(registrationClass owner) {
		if(owner == null) {
			throw new IllegalArgumentException("A card must belong to a registered customer!");
		}
		this.owner=owner;
		this.frozen = false;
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
}
