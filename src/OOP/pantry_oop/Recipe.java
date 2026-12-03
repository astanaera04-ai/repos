package OOP.pantry_oop;

import java.util.LinkedHashMap;
import java.util.Map;

// Рецепт: атауы, неше адамға арналғаны және керек ингредиенттер (атауы → мөлшері)
public class Recipe implements Scalable {
    private final String name;
    private int servings;
    private final Map<String, Double> ingredients = new LinkedHashMap<>();

    public Recipe(String name, int servings) {
        this.name = name;
        this.servings = servings;
    }

    public String getName() {
        return name;
    }

    public int getServings() {
        return servings;
    }

    public Map<String, Double> getIngredients() {
        return ingredients;
    }

    public Recipe addIngredient(String ingredientName, double amount) {
        ingredients.put(ingredientName, amount);
        return this; // recipe.addIngredient(...).addIngredient(...) деп жазу үшін
    }

    // Рецептті көбейту/азайту: барлық мөлшер factor есе өзгереді
    @Override
    public void scale(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("❌ Коэффициент 0-ден көп болуы керек!");
        }
        servings = (int) Math.round(servings * factor);
        ingredients.replaceAll((key, amount) -> amount * factor);
        System.out.println("🔁 " + name + " рецепті " + Ingredient.format(factor) + " есе өзгертілді → " + servings + " адамға");
    }

    // Басқа санға арналған көшірме (түпнұсқа өзгермейді)
    public Recipe forServings(int newServings) {
        Recipe copy = new Recipe(name, servings);
        copy.ingredients.putAll(ingredients);
        copy.scale((double) newServings / servings);
        return copy;
    }

    public void showInfo() {
        System.out.println("📖 " + name + " (" + servings + " адамға)");
        for (Map.Entry<String, Double> e : ingredients.entrySet()) {
            System.out.println("  - " + e.getKey() + ": " + Ingredient.format(e.getValue()));
        }
    }
}
