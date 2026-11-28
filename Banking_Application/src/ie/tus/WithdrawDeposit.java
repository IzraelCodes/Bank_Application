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

	public static BigDecimal withdraw(CurrentAccount account, BigDecimal amount) {
		checkAccountAndAmount(account, amount, "Withdrawal");
		if (amount.compareTo(account.getBalance()) > 0) {
			throw new IllegalArgumentException("Insufficient funds! Your balance is EUR "
					+ account.getBalance().setScale(2, RoundingMode.HALF_UP));
		}
		account.applyWithdrawal(amount);
		return account.getBalance();
	}

	private static void checkAccountAndAmount(CurrentAccount account, BigDecimal amount, String type) {
		if (account == null) {
			throw new IllegalArgumentException("You need a current account first!");
		}
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException(type + " amount must be greater than zero!");
		}
		if (amount.scale() > 2) {
			throw new IllegalArgumentException("Amount can have at most 2 decimal places!");
		}
	}

}