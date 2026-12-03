package OOP.BANK_SYSTEM_OOP;

// Жинақ шоты: баланс теріс бола алмайды, бірақ пайыз қосылады.
public class SavingsAccount extends BankAccount {
    private final double interestRate;

    public SavingsAccount(String ownerName, int balance, double interestRate) {
        super(ownerName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(int amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "❌ " + ownerName + ": қаражат жеткіліксіз! Баланс: " + balance + " тг");
        }
        balance -= amount;
        history.add("-" + amount + " тг алынды");
        System.out.println(ownerName + ": -" + amount + " тг. Жаңа баланс: " + balance + " тг");
    }

    public void addInterest() {
        int interest = (int) Math.round(balance * interestRate);
        balance += interest;
        history.add("+" + interest + " тг пайыз (" + (interestRate * 100) + "%)");
        System.out.println(ownerName + " балансына +" + (interestRate * 100) + "% қосылды. Жаңа баланс: " + balance + " тг");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("   Пайыз: " + (interestRate * 100) + "%");
    }
}
