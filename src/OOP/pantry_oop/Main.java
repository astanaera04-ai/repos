package OOP.pantry_oop;

public class Main {
    public static void main(String[] args) {
        Pantry pantry = new Pantry();
        pantry.addIngredient(new Ingredient("Ұн", 1000, "г"));
        pantry.addIngredient(new Ingredient("Қант", 300, "г"));
        pantry.addIngredient(new Ingredient("Тұз", 100, "г"));
        pantry.addIngredient(new PerishableIngredient("Сүт", 1000, "мл", 3));
        pantry.addIngredient(new PerishableIngredient("Жұмыртқа", 6, "дана", 7));
        pantry.addIngredient(new PerishableIngredient("Қаймақ", 200, "г", 1));
        System.out.println();
        pantry.showAll();

        Recipe pancakes = new Recipe("Құймақ", 2)
                .addIngredient("Ұн", 200)
                .addIngredient("Сүт", 300)
                .addIngredient("Жұмыртқа", 2)
                .addIngredient("Қант", 30)
                .addIngredient("Тұз", 2);

        System.out.println();
        pancakes.showInfo();

        // Scalable: 6 адамға арналған нұсқа (түпнұсқа өзгермейді)
        System.out.println();
        Recipe bigPancakes = pancakes.forServings(6);
        bigPancakes.showInfo();

        System.out.println("\n=== Тамақ дайындау ===");
        try {
            pantry.cook(pancakes);
            pantry.cook(bigPancakes); // ❌ сүт пен жұмыртқа жетпейді
        } catch (NotEnoughIngredientException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        pantry.nextDay();
        pantry.removeExpired();
        System.out.println();
        pantry.showAll();

        System.out.println("\nҚұймақты тағы жасауға бола ма? " + (pantry.canCook(pancakes) ? "Иә ✅" : "Жоқ ❌"));
    }
}
