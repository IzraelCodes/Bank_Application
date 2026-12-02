package ie.tus;
import java.math.*;
import java.time.*;
public class Transaction {

	public static final String DEPOSIT = "DEPOSIT";
	public static final String WITHDRAWAL = "WITHDRAWAL";
	private final BigDecimal amount;
	public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter, String description) {
		this.amount = amount;
		
	}
	public BigDecimal getAmount() {
		return amount;
	}
}
