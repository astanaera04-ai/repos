package OOP.BANK_SYSTEM_OOP;

import java.util.ArrayList;

// Барлық шоттарға ортақ абстрактты класс.
// withdraw() әр шотта әртүрлі жұмыс істейді, сондықтан ол abstract.
public abstract class BankAccount {
    private static int nextNumber = 1000;

    private final int accountNumber;
    protected String ownerName;
    protected int balance;
    protected ArrayList<String> history = new ArrayList<>();

    public BankAccount(String ownerName, int balance) {
        this.accountNumber = nextNumber++;
        this.ownerName = ownerName;
        this.balance = balance;
        history.add("Шот ашылды: " + balance + " тг");
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("❌ Сома 0-ден көп болуы керек!");
            return;
        }
        balance += amount;
        history.add("+" + amount + " тг салынды");
        System.out.println(ownerName + ": +" + amount + " тг. Жаңа баланс: " + balance + " тг");
    }

    public abstract void withdraw(int amount) throws InsufficientFundsException;

    // Бір шоттан екінші шотқа ақша аудару
    public void transfer(BankAccount to, int amount) throws InsufficientFundsException {
        withdraw(amount);
        to.deposit(amount);
        history.add(to.getOwnerName() + "-ға " + amount + " тг аударылды");
    }

    public void showHistory() {
        System.out.println("=== " + ownerName + " (№" + accountNumber + ") тарихы ===");
        for (String record : history) {
            System.out.println("  • " + record);
        }
    }

    public void showInfo() {
        System.out.println("№" + accountNumber + " | " + ownerName + " | Баланс: " + balance + " тг");
    }
}
