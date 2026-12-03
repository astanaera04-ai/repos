package OOP.Library_OOP;

public class Main {
    public static void main(String[] args) {

        Library library = new Library("Астана кітапханасы");

        library.addItem(new Book("Абай жолы", "М.Әуезов", 892));
        library.addItem(new Book("Көшпенділер", "І.Есенберлин", 1008));
        library.addItem(new Magazine("National Geographic", "Редакция", 205));
        System.out.println();

        library.showAll();
        System.out.println();

        try {
            library.borrowItem("Абай жолы");
            library.borrowItem("National Geographic");
            library.borrowItem("Абай жолы"); // ❌ екінші рет алуға болмайды
        } catch (ItemAlreadyBorrowedException e) {
            System.out.println(e.getMessage());
        }
        library.borrowItem("Гарри Поттер"); // ❌ мұндай кітап жоқ
        System.out.println();

        library.readItem("Абай жолы");
        library.readItem("National Geographic");
        System.out.println();

        library.showAvailable();
        System.out.println();

        System.out.println("=== Қайтару ===");
        library.returnItem("Абай жолы");
        library.returnItem("Көшпенділер"); // ❌ алынбаған
        System.out.println();

        library.showAll();
    }
}
