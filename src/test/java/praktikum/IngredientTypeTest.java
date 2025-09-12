package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTypeTest {

    @Test
    public void testIngredientType_Sauce() {
        IngredientType sauce = IngredientType.SAUCE;
        assertEquals("SAUCE", sauce.toString());
    }

    @Test
    public void testIngredientType_Filling() {
        IngredientType filling = IngredientType.FILLING;
        assertEquals("FILLING", filling.toString());
    }
}