package OOP.BANK_SYSTEM_OOP;

import java.util.ArrayList;

// Банк барлық шоттарды сақтайды және оларды нөмірі бойынша табады.
public class Bank {
    private final String name;
    private final ArrayList<BankAccount> accounts = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void openAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("✅ " + account.getOwnerName() + " үшін №" + account.getAccountNumber() + " шот ашылды");
    }

    public BankAccount findAccount(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public int totalBalance() {
        int total = 0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public void showAll() {
        System.out.println("=== 🏦 " + name + " ===");
        for (BankAccount account : accounts) {
            account.showInfo(); // полиморфизм: әр шот өз showInfo()-ын шақырады
        }
        System.out.println("Банктегі жалпы ақша: " + totalBalance() + " тг");
    }
}
