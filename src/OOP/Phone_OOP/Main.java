package OOP.Phone_OOP;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone("iPhone", 89, 128);
        phone.call();
        phone.connect();
        phone.installApp("WhatsApp");
        phone.showBattery();

        System.out.println("\n=== Зарядтау ===");
        try {
            phone.charge(5);
            phone.charge(15);   // 100%-дан аспайды
            phone.charge(-10);  // ❌ қате
        } catch (InvalidBatteryException e) {
            System.out.println(e.getMessage());
        }
        phone.showBattery();

        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(phone);
        phones.add(new BasicPhone("Nokia", 75, "Kcell"));
        phones.add(new BasicPhone("Sony", 65, "Beeline"));
        phones.add(new SmartPhone("Samsung", 55, 8));

        System.out.println("\n=== Барлық телефондар ===");
        for (Phone p : phones) {
            p.call();
            p.connect(); // полиморфизм: смартфон 5G, қарапайым телефон 2G
            if (p instanceof Chargeable chargeable) {
                chargeable.showBattery();
            }
            System.out.println();
        }
    }
}
