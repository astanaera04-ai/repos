package OOP.BANK_SYSTEM_OOP;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Kaspi Bank");

        SavingsAccount aliya = new SavingsAccount("Әлия", 100000, 0.05);
        CreditAccount bek = new CreditAccount("Бек", 20000, 50000);
        bank.openAccount(aliya);
        bank.openAccount(bek);

        System.out.println("\n=== Операциялар ===");
        aliya.deposit(15000);
        aliya.addInterest();
        try {
            bek.withdraw(60000);           // кредит есебінен: баланс -40000
            aliya.transfer(bek, 30000);
            aliya.withdraw(1000000);       // ❌ қате шығады
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        try {
            bek.withdraw(100000);          // ❌ лимит жетпейді
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        bank.showAll();

        System.out.println();
        aliya.showHistory();
        bek.showHistory();

        BankAccount found = bank.findAccount(bek.getAccountNumber());
        System.out.println("\nІздеу: №" + bek.getAccountNumber() + " → " + (found != null ? found.getOwnerName() : "табылмады"));
    }
}
