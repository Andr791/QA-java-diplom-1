package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BurgerTest {

    @Test
    public void testSetBuns() {
        Bun bun = mock(Bun.class);
        Burger burger = new Burger();
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void testAddIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient1 = new Ingredient(IngredientType.SAUCE, "Lettuce", 0.25f);
        Ingredient ingredient2 = new Ingredient(IngredientType.FILLING, "Chicken", 1.50f);

        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        assertEquals(2, burger.ingredients.size());
        assertEquals("Lettuce", burger.ingredients.get(0).getName());
        assertEquals(0.25f, burger.ingredients.get(0).getPrice());
        assertEquals("Chicken", burger.ingredients.get(1).getName());
        assertEquals(1.50f, burger.ingredients.get(1).getPrice());
    }

    @Test
    public void testRemoveIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient1 = new Ingredient(IngredientType.SAUCE, "Lettuce", 0.25f);
        Ingredient ingredient2 = new Ingredient(IngredientType.FILLING, "Chicken", 1.50f);

        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);
        burger.removeIngredient(1); // Удаляем ингредиент с индексом 1

        // Проверяем, что ингредиент был удален
        assertEquals(1, burger.ingredients.size());
        assertEquals("Lettuce", burger.ingredients.get(0).getName());
        assertEquals(0.25f, burger.ingredients.get(0).getPrice());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1, 'Tomato, Lettuce, Cheese, '",
            "1, 2, 'Lettuce, Cheese, Tomato, '"
    })
    public void testMoveIngredient(int index, int newIndex, String expectedIngredients) {
        Burger burger = new Burger();
        Ingredient ingredient1 = new Ingredient(IngredientType.SAUCE, "Lettuce", 0.25f);
        Ingredient ingredient2 = new Ingredient(IngredientType.SAUCE, "Tomato", 0.30f);
        Ingredient ingredient3 = new Ingredient(IngredientType.FILLING, "Cheese", 0.50f);

        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);
        burger.addIngredient(ingredient3);

        burger.moveIngredient(index, newIndex);

        StringBuilder actualIngredients = new StringBuilder();
        for (Ingredient ingredient : burger.ingredients) {
            actualIngredients.append(ingredient.getName()).append(", ");
        }

        assertEquals(expectedIngredients, actualIngredients.toString());
    }

    @Test
    public void testGetPrice() {
            Bun bun = new Bun("Regular Bun", 1.50f);
            Ingredient ingredient1 = new Ingredient(IngredientType.FILLING, "Lettuce", 0.25f);
            Ingredient ingredient2 = new Ingredient(IngredientType.FILLING, "Beef patty", 4.00f);

            Burger burger = new Burger();
            Burger burgerSpy = Mockito.spy(burger);
            burgerSpy.bun = bun;
            burgerSpy.ingredients.add(ingredient1);
            burgerSpy.ingredients.add(ingredient2);

            assertEquals(1.50f + 0.25f + 4.00f + 1.50f, burgerSpy.getPrice());
        }

    @Test
    public void testGetReceipt() {
        Bun bun = mock(Bun.class);
        when(bun.getName()).thenReturn("Regular Bun");

        Ingredient ingredient1 = mock(Ingredient.class);
        when(ingredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient1.getName()).thenReturn("Lettuce");

        Ingredient ingredient2 = mock(Ingredient.class);
        when(ingredient2.getType()).thenReturn(IngredientType.FILLING);
        when(ingredient2.getName()).thenReturn("Beef patty");

        Burger burger = new Burger();
        Burger burgerSpy = Mockito.spy(burger);

        burgerSpy.bun = bun;
        burgerSpy.ingredients.add(ingredient1);
        burgerSpy.ingredients.add(ingredient2);

        when(burgerSpy.getPrice()).thenReturn(7.25f);

        String expectedReceipt = "(==== Regular Bun ====)\r\n" +
                "= sauce Lettuce =\r\n" +
                "= filling Beef patty =\r\n" +
                "(==== Regular Bun ====)\r\n" +
                "\r\n" +
                "Price: 7,250000" + "\r\n";

        assertEquals(expectedReceipt, burgerSpy.getReceipt());
    }
}