package ie.tus;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class CurrentAccount {
	private static final String COUNTRYCODE = "IE"; // 2 characters 
	private static final String BANKCODE = "IZBK"; //4 characters 
	private static final String SORTCODE = "9000001"; //6 characters together = 12, 12 left to complete IBAN 22 Standard
	private static final Set<String> usedIbans = new HashSet<>(); // COULD VERY MUCH COULD implement saving addresses and stuff (WIP)
	private static final Random random = new Random();
	

}
