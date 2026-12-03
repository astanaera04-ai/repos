package OOP.BANK_SYSTEM_OOP;

// Шотта ақша (немесе кредит лимиті) жетпегенде лақтырылатын қате
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
