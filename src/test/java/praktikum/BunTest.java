package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    @Test
    public void testGetName() {
        Bun bun = new Bun("Cinnamon Bun", 2.50f);
        assertEquals("Cinnamon Bun", bun.getName());
    }

    @Test
    public void testGetPrice() {
        Bun bun = new Bun("Cinnamon Bun", 2.50f);
        assertEquals(2.50f, bun.getPrice());
    }
}