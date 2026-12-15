package com.thainguyen.app;

import com.thainguyen.app.model.*;
import com.thainguyen.app.record.*;
import com.thainguyen.app.exception.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.fail;
import java.math.BigDecimal;
import java.util.*;

public class MainTest {
    @Test
    @DisplayName("Item must have non-empty SKU and non-negative unit price.")
    void validItemArgs() {
        assertThrows(IllegalArgumentException.class, () -> {
            Item item1 = new Item("", "no SKU lookin ahh", new BigDecimal("-1.00"));
        });
    }
    @Test
    @DisplayName("Ensure Item.equals() compares by sku.")
    void testEqualsAndHashCode() {
        Item item1 = new Item("SKU-1", "soap", new BigDecimal("3.99"));
        Item item2 = new Item("SKU-1", "bar of soap", new BigDecimal("3.99"));
        assertEquals(item1, item2);
        assertEquals(item1.hashCode(), item2.hashCode());
    }
    @Test
    @DisplayName("Ensure Item.toString() prints out in proper format.")
    void testToString() {
        Item item1 = new Item("SKU-1", "soap", new BigDecimal("3.99"));
        assertEquals(item1.toString(), "<Item> sku: SKU-1, name: soap, unitPrice: 3.99");
    }

    @Test
    @DisplayName("Inventory ensures quantity doesn't fall negative.")
    void testOverPickingInventory() {
        Inventory inv = new Inventory();
        inv.receive("SKU-1", 3);
        assertThrows(IllegalStateException.class, () -> inv.pick("SKU-1", 4));
    }
    @Test
    @DisplayName("Test receive() and sortedReport() method.")
    void testReceiveAndSortedReport() {
        Inventory inv1 = new Inventory();
        inv1.receive("SKU-1", 3);
        Inventory inv2 = new Inventory();
        inv2.receive(new HashMap<String, Integer>(Map.of(
            "SKU-2", 5,
            "SKU-1", 5,
            "SKU-3", 10
        )));
        inv1.receive(new HashMap<String, Integer>(inv2.sortedReport()));
        
        assertEquals(inv1.quantity("SKU-1"), 8);
        assertEquals(inv1.quantity("SKU-2"), inv2.quantity("SKU-2"));
    }

    @Test
    @DisplayName("Using: HashSet, TreeSet, LinkedHashMap, ArrayDeque, PriorityDeque.")
    void testCollections() {
        // 1) scan LPN-1, LPN-2, LPN-1 and print "Duplicate scan" for the repeat
        HashSet<String> scanner = new HashSet<>(List.of(
            "LPN-1",
            "LPN-2",
            "LPN-1"
        ));
        assertEquals(scanner, new HashSet<String>(Set.of(
            "LPN-1",
            "LPN-2"
        )));
        List<String> list = List.of(
            "LPN-2",
            "LPN-3"
        );
        assertThrows(IllegalArgumentException.class, () -> {
            list.forEach((b) -> {
                if (!scanner.add(b)) { throw new IllegalArgumentException("Scanner should not have duplicates! -> " + b); }
            });
        });

        // 2) store the following aisle-bins "A-07", "A-02", "B-01", "A-05"; 
        // print a) them in order, 
        // b) the first free bin at or after A-04, and 
        // c) only aisle A's bins.
        TreeSet<String> bins = new TreeSet<>(Set.of(
            "A-07",
            "A-02",
            "B-01",
            "A-05"
        ));
        bins.forEach(System.out::println);
        assertEquals("A-05", bins.ceiling("A-04"));
        assertEquals("A-02", bins.floor("A-04"));
        bins.forEach(b -> { // print only aisle A's bins
            if (b.charAt(0) == 'A') { System.out.println(b); }
        });

        // 3) order lines SKU-300 → 1(qty), SKU-100 → 2, SKU-200 → 4, printed
        // in the order the orders were entered.
        LinkedHashMap<String, Integer> orders = new LinkedHashMap<>();
        List.of(
            Map.entry("SKU-300", 1),
            Map.entry("SKU-100", 2),
            Map.entry("SKU-200", 4)
        ).forEach(e -> orders.put(e.getKey(), e.getValue()));

        // Order order1 = new Order(10, "Bob", 1);
        // Order order2 = new Order(3, "Alice", 2);
        Order order3 = new Order(11, "Bob", 3);
        Order order4 = new Order(11, "Bob", 3);
        assertEquals(order3, order4);
        // 4) queue 3 items and pick the first one out.
        
        
        // 5) create an urgency queue of Orders, handing out the most urgent one always.
    }

    @Test
    @DisplayName("Test PickStrategy interface and StorageLocation abstract class and concrete Bin/PalletRack.")
    void testStorageLocAndPickStrategy() {
        List<StorageLocation> locations = List.of(
            new Bin("A-01"),
            new PalletRack("R-10")
        );
        for (StorageLocation l : locations) {
            boolean canHold200 = l.canHold(200);
            // System.out.println("Can %s hold 200? %B".formatted(l.code(), canHold200));
            if (canHold200) { l.store(200); }
            System.out.println(l.toString() + "\n");
        }

        assertThrows(IllegalStateException.class, () -> locations.get(0).store(60));
    }
}
