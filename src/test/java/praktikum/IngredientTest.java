package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {

    @Test
    public void testGetPrice() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Cinnamon", 1.50f);
        assertEquals(1.50f, ingredient.getPrice());
    }

    @Test
    public void testGetName() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Tomato", 0.75f);
        assertEquals("Tomato", ingredient.getName());
    }

    @Test
    public void testGetType() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Chicken", 3.00f);
        assertEquals(IngredientType.SAUCE, ingredient.getType());
    }
}