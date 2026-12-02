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
	@Test
	void openingBalanceIsRecordedAsFirstTransaction() {
		List<Transaction> history = account.getTransactionHistory();
		assertEquals(1, history.size());
		assertsEquals(Transaction.DEPOSIT, history.get(0).getType());
		assertsEquals(new BigDecimal("100.00"), history.get(0).getAmount());
		assertsEquals("Opening balance", history.get(0).getDescription());
	}

}
