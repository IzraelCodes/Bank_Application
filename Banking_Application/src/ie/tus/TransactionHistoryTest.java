package ie.tus;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.*;
import java.time.*;
import java.util.*;
import java.math.*;

import org.junit.*;

import org.junit.jupiter.api.Test;

class TransactionHistoryTest {

	private registrationClass customer;
	private CurrentAccount account;
	
	@BeforeEach
	void setUp() {
		customer = new registrationClass("10000001", "Izzy", "Smith", "Izzy@example.com","password123");
		account = customer.openCurrentAccount(new BigDecimal("100.00"));
	}
	
	// -- Check the history --
	//MY ACCEPTANCE CRITERIA ARE AS LISTED
	//ACCEPT 1. Deposits and wisthdrawals appear in the history
	@Test
	void newAccountHasNoTransactions() {
		assertsEquals(0, account.getTransactionHistory().size());
	}
	@Test
	void depositIsRecorded() {
		WithdrawDeposit.deposit(account, new BigDecimal("50"));
	}
	

}
