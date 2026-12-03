package OOP.pantry_oop;

// Қоймадағы ингредиент: атауы, мөлшері және өлшем бірлігі (г, мл, дана)
public class Ingredient {
    private final String name;
    private double quantity;
    private final String unit;

    public Ingredient(String name, double quantity, String unit) {
        if (quantity < 0) {
            throw new IllegalArgumentException("❌ Мөлшер теріс бола алмайды!");
        }
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void add(double amount) {
        quantity += amount;
    }

    public void use(double amount) {
        quantity -= amount;
    }

    // Кәдімгі ингредиент бұзылмайды (тұз, қант, ұн т.б.)
    public boolean isExpired() {
        return false;
    }

    public void showInfo() {
        System.out.println("  " + name + ": " + format(quantity) + " " + unit);
    }

    static String format(double value) {
        return value == Math.floor(value) ? String.valueOf((long) value) : String.format("%.1f", value);
    }
}
