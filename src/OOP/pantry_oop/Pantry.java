package OOP.pantry_oop;

import java.util.ArrayList;
import java.util.Map;

// Қойма (pantry): ингредиенттерді сақтайды және рецепт бойынша тамақ дайындайды
public class Pantry {
    private final ArrayList<Ingredient> ingredients = new ArrayList<>();

    public void addIngredient(Ingredient ingredient) {
        Ingredient existing = find(ingredient.getName());
        if (existing != null && !(existing instanceof PerishableIngredient)) {
            existing.add(ingredient.getQuantity());
        } else {
            ingredients.add(ingredient);
        }
        System.out.println("✅ " + ingredient.getName() + " қосылды: " + Ingredient.format(ingredient.getQuantity()) + " " + ingredient.getUnit());
    }

    public Ingredient find(String name) {
        for (Ingredient i : ingredients) {
            if (i.getName().equals(name)) return i;
        }
        return null;
    }

    // Мерзімі біткендерді есептемей, қолданылатын мөлшер
    public double available(String name) {
        double total = 0;
        for (Ingredient i : ingredients) {
            if (i.getName().equals(name) && !i.isExpired()) {
                total += i.getQuantity();
            }
        }
        return total;
    }

    // Рецептке бәрі жете ме? Жетпесе — не жетпейтінін айтатын exception
    public void checkRecipe(Recipe recipe) throws NotEnoughIngredientException {
        StringBuilder missing = new StringBuilder();
        for (Map.Entry<String, Double> e : recipe.getIngredients().entrySet()) {
            double have = available(e.getKey());
            if (have < e.getValue()) {
                missing.append("\n   • ").append(e.getKey())
                        .append(": керек ").append(Ingredient.format(e.getValue()))
                        .append(", бар ").append(Ingredient.format(have));
            }
        }
        if (missing.length() > 0) {
            throw new NotEnoughIngredientException("❌ " + recipe.getName() + " дайындауға жетпейді:" + missing);
        }
    }

    public boolean canCook(Recipe recipe) {
        try {
            checkRecipe(recipe);
            return true;
        } catch (NotEnoughIngredientException e) {
            return false;
        }
    }

    public void cook(Recipe recipe) throws NotEnoughIngredientException {
        checkRecipe(recipe);
        for (Map.Entry<String, Double> e : recipe.getIngredients().entrySet()) {
            double need = e.getValue();
            for (Ingredient i : ingredients) {
                if (need <= 0) break;
                if (i.getName().equals(e.getKey()) && !i.isExpired()) {
                    double take = Math.min(need, i.getQuantity());
                    i.use(take);
                    need -= take;
                }
            }
        }
        ingredients.removeIf(i -> i.getQuantity() <= 0);
        System.out.println("🍳 " + recipe.getName() + " дайын! (" + recipe.getServings() + " адамға)");
    }

    // Бір күн өтті: тез бұзылатын өнімдердің мерзімі азаяды
    public void nextDay() {
        for (Ingredient i : ingredients) {
            if (i instanceof PerishableIngredient p) {
                p.nextDay();
            }
        }
        System.out.println("🌙 Бір күн өтті...");
    }

    public void removeExpired() {
        for (Ingredient i : ingredients) {
            if (i.isExpired()) {
                System.out.println("🗑️ " + i.getName() + " лақтырылды (мерзімі біткен)");
            }
        }
        ingredients.removeIf(Ingredient::isExpired);
    }

    public void showAll() {
        System.out.println("=== 🥫 Қойма ===");
        for (Ingredient i : ingredients) {
            i.showInfo(); // полиморфизм: PerishableIngredient мерзімін де көрсетеді
        }
    }
}
