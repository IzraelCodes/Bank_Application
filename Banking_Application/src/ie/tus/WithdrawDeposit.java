package ie.tus;
import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class WithdrawDeposit {
	
	public static BigDecimal deposit(CurrentAccount account, BigDecimal amount) {
		checkAccountAndAmount(account, amount, "Deposit");
		account.applyDeposit(amount);
		return account.getBalance();
	}

}