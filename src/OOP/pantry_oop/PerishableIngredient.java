package OOP.pantry_oop;

// Тез бұзылатын ингредиент (сүт, жұмыртқа, ет): жарамдылық мерзімі бар
public class PerishableIngredient extends Ingredient {
    private int daysLeft;

    public PerishableIngredient(String name, double quantity, String unit, int daysLeft) {
        super(name, quantity, unit);
        this.daysLeft = daysLeft;
    }

    public int getDaysLeft() {
        return daysLeft;
    }

    // Бір күн өтті
    public void nextDay() {
        if (daysLeft > 0) daysLeft--;
    }

    @Override
    public boolean isExpired() {
        return daysLeft <= 0;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println(isExpired()
                ? "     ❌ Мерзімі біткен!"
                : "     ⏳ " + daysLeft + " күн қалды");
    }
}
