package com.thainguyen.app.model;

import java.util.*;
import com.thainguyen.app.exception.ItemNotFoundException;

public class Inventory {
    private final HashMap<String, Integer> inventory = new HashMap<>();

    /**
     * Receive a sku-quantity pair and add it to existing inventory.
     * 
     * @param sku the sku key in sku-qty pair
     * @param qty the qty value in sku-qty pair
     */
    public void receive(String sku, int qty) {
        if (qty <= 0) { throw new IllegalArgumentException("Quantity must be positive."); }
        inventory.merge(sku, qty, Integer::sum);
    }
    /**
     * Receive a hashmap of sku-qty pairs and merge it with the existing inventory.
     * 
     * @param inv the hashmap to merge into existing inventory
     */
    public void receive(HashMap<String, Integer> inv) {
        if (inv == null || inv.isEmpty()) { return; }
        inv.forEach((key, val) -> receive(key, val));
    }

    /**
     * Pick out a given amount of quantity from a sku-qty pair in the inventory.
     * 
     * @param sku
     * @param qty
     */
    public void pick(String sku, int amount) {
        if (!inventory.containsKey(sku)) { throw new ItemNotFoundException(sku); }
        if (inventory.get(sku) - amount < 0) { throw new IllegalStateException("Not enough in stock to pick asked amount."); } 
        inventory.merge(sku, -amount, Integer::sum);
    }

    public int quantity(String sku) { return inventory.get(sku); }

    public TreeMap<String, Integer> sortedReport() { return new TreeMap<>(inventory); }

}
