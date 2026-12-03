package OOP.BANK_SYSTEM_OOP;

// Кредиттік шот: баланс теріс бола алады, бірақ кредит лимитінен аспайды.
public class CreditAccount extends BankAccount {
    private final int creditLimit;

    public CreditAccount(String ownerName, int balance, int creditLimit) {
        super(ownerName, balance);
        this.creditLimit = creditLimit;
    }

    public int getCreditLimit() {
        return creditLimit;
    }

    @Override
    public void withdraw(int amount) throws InsufficientFundsException {
        if (amount > balance + creditLimit) {
            throw new InsufficientFundsException(
                    "❌ " + ownerName + ": лимит жетпейді! Қолжетімді: " + (balance + creditLimit) + " тг");
        }
        balance -= amount;
        history.add("-" + amount + " тг алынды");
        System.out.println(ownerName + ": -" + amount + " тг. Жаңа баланс: " + balance + " тг");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("   Кредит лимиті: " + creditLimit + " тг");
    }
}
