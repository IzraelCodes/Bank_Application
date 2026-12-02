package ie.tus;
import java.math.*;
import java.time.*;
public class Transaction {

	public static final String DEPOSIT = "DEPOSIT";
	public static final String WITHDRAWAL = "WITHDRAWAL";
	private final BigDecimal amount;
	private final String type;
	public Transaction(String type,BigDecimal amount) {
		this.amount = amount.setScale(2, RoundingMode.HALF_UP);
		this.type = type;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public String getType() {
		return type;
	}
}
//