package ie.tus;


import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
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
	//ACCEPT 2. Check how much was spent/ADDED <-
	@Test
	void newAccountHasNoTransactions() {
		assertEquals(0, account.getTransactionHistory().size());
	}
	@Test
	void depositIsRecorded() {
		WithdrawDeposit.deposit(account, new BigDecimal("50"));
		assertEquals(1, account.getTransactionHistory().size());
		assertEquals(new BigDecimal("50.00"), account.getTransactionHistory().get(0).getAmount());
		
	}
	@Test
	void withdrawalIsRecorded() {
		WithdrawDeposit.deposit(account, new BigDecimal("100"));
		WithdrawDeposit.withdraw(account, new BigDecimal("30"));
		assertEquals(2, account.getTransactionHistory().size());
		assertEquals("WITHDRAWAL", account.getTransactionHistory().get(1).getType());
	}
	@Test
	void totalIsShowAddedAndSpent() {
		WithdrawDeposit.deposit(account, new BigDecimal("100"));
		WithdrawDeposit.withdraw(account, new BigDecimal("30"));
		assertEquals(new BigDecimal("100.00"), account.getTotalAdded());
		assertEquals(new BigDecimal("30.00"), account.getTotalSpent());
		
	}
	@Test
	void failedWithdrawalIsNotRecord() {
	assertThrows(IllegalArgumentException.class,() -> WithdrawDeposit.withdraw(account, new BigDecimal("10")));
	assertEquals(0, account.getTransactionHistory().size());
	}
	@Test
	void historyCannotBeChanged(){
		
	}
	

}
