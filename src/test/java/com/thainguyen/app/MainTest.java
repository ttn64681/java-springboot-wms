package com.thainguyen.app;

import com.thainguyen.app.model.*;
import com.thainguyen.app.exception.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.fail;
import java.math.BigDecimal;

public class MainTest {
    @Test
    @DisplayName("Item must have non-empty SKU and non-negative unit price.")
    void validItemArgs() {
        assertThrows(IllegalArgumentException.class, () -> {
            Item item1 = new Item("", "no SKU lookin ahh", new BigDecimal(-1.00));
        });
    }
    @Test
    @DisplayName("Ensure Item.equals() compares by sku.")
    void testEqualsAndHashCode() {
        Item item1 = new Item("SKU-1", "soap", new BigDecimal(3.99));
        Item item2 = new Item("SKU-1", "bar of soap", new BigDecimal(3.99));
        assertEquals(item1, item2);
        assertEquals(item1.hashCode(), item2.hashCode());
    }
    @Test
    @DisplayName("Ensure Item.toString() prints out in proper format.")
    void testToString() {
        Item item1 = new Item("SKU-1", "soap", new BigDecimal(3.99));
        assertEquals(item1.toString(), "<Item> sku: SKU-1, name: soap, unitPrice: 3.99");
    }

    @Test
    @DisplayName("Inventory ensures quantity doesn't fall negative.")
    void testOverPickingInventory() {
        Inventory inv = new Inventory();
        inv.receive("SKU-1", 3);
        assertThrows(IllegalStateException.class, () -> inv.pick("SKU-1", 4));
    }
}
