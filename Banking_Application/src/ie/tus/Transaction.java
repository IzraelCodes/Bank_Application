package ie.tus;
import java.math.*;
import java.time.*;
public class Transaction {

	public static final String DEPOSIT = "DEPOSIT";
	public static final String WITHDRAWAL = "WITHDRAWAL";
	private final BigDecimal amount;
	public Transaction(BigDecimal amount) {
		this.amount = amount.setScale(2, RoundingMode.HALF_UP);
		
	}
	public BigDecimal getAmount() {
		return amount;
	}
}
