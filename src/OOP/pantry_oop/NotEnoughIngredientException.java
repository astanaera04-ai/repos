package OOP.pantry_oop;

// Рецептке ингредиент жетпегенде лақтырылатын қате
public class NotEnoughIngredientException extends Exception {
    public NotEnoughIngredientException(String message) {
        super(message);
    }
}
